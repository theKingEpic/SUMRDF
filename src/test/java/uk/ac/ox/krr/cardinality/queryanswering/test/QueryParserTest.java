package uk.ac.ox.krr.cardinality.queryanswering.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.Test;

import uk.ac.ox.krr.cardinality.model.ResourceType;
import uk.ac.ox.krr.cardinality.queryanswering.model.Query.Atom;
import uk.ac.ox.krr.cardinality.queryanswering.model.SPARQLQuery;
import uk.ac.ox.krr.cardinality.queryanswering.util.Prefixes;
import uk.ac.ox.krr.cardinality.util.Dictionary;

public class QueryParserTest {
	
	@Test(expected =IllegalArgumentException.class )
	public void testFailParser() throws IOException {
		new SPARQLQuery("SELECT ?X WHERE { ?X ?Y ?Z .}", new Dictionary(), new Prefixes());
		new SPARQLQuery("SELECT ?X WHERE { ?X <p> ?Z.}", new Dictionary(), new Prefixes());
		new SPARQLQuery("SELECT ?X WHERE { ?X <p> <a>.}", new Dictionary(), new Prefixes());
	}
	
	@Test 
	public void testType() {
		String queryText = "PREFIX rdf:     <http://www.w3.org/1999/02/22-rdf-syntax-ns#>\n" + 
				"PREFIX dc:      <http://purl.org/dc/elements/1.1/>\n" + 
				"PREFIX dcterms: <http://purl.org/dc/terms/>\n" + 
				"PREFIX bench:   <http://localhost/vocabulary/bench/>\n" + 
				"PREFIX xsd:     <http://www.w3.org/2001/XMLSchema#> \n" + 
				"\n" + 
				"SELECT ?journal ?yr WHERE {\n" + 
				"  ?journal rdf:type bench:Journal .\n" + 
				"  ?journal dc:title \"Journal 1 (1940)\"^^xsd:string .\n" + 
				"  ?journal dcterms:issued ?yr .\n" + 
				"}";
		try {
			new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
		
		} catch (Exception e) {
			e.printStackTrace();
			fail();
		}

		
	}
	
	@Test
	public void testCorrectParser() {
		String queryText = "SELECT ?X WHERE { ?X <p> ?Z .}";
		try {
			SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
			Atom atom = query.m_atoms[0];
			assertFalse(atom.boundSubject);
			assertFalse(atom.boundObject);
			assertFalse(atom.equalityCheck);
			assertNotSame(atom.subjectIndex, atom.objectIndex);
			assertNotSame(atom.subjectIndex, atom.predicateIndex);
			assertNotSame(atom.objectIndex, atom.predicateIndex);
			assertNotNull(query.m_bindings[atom.predicateIndex]);
			assertEquals(ResourceType.IRI_REFERENCE, query.m_bindings[atom.predicateIndex].resourceType);
			assertEquals(ResourceType.VARIABLE, query.m_bindings[atom.subjectIndex].resourceType);
		} catch (IOException e) {
			fail("the query should have been parsed");
		}
		
		queryText = "SELECT ?X WHERE { ?X <p> <a> .}";
		try {
			SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
			Atom atom = query.m_atoms[0];
			assertFalse(atom.boundSubject);
			assertTrue(atom.boundObject);
			assertFalse(atom.equalityCheck);
			assertNotSame(atom.subjectIndex, atom.objectIndex);
			assertNotSame(atom.subjectIndex, atom.predicateIndex);
			assertNotSame(atom.objectIndex, atom.predicateIndex);
			assertEquals(ResourceType.IRI_REFERENCE, query.m_bindings[atom.predicateIndex].resourceType);
			assertEquals(ResourceType.VARIABLE, query.m_bindings[atom.subjectIndex].resourceType);
			assertEquals(ResourceType.IRI_REFERENCE, query.m_bindings[atom.objectIndex].resourceType);

		} catch (IOException e) {
			fail("the query should have been parsed");
		}
	}
	
	@Test
	public void testEqualityCheck() {
		String queryText = "SELECT ?X WHERE { ?X <p> ?X .}";
		try {
			SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
			Atom atom = query.m_atoms[0];
			assertFalse(atom.boundSubject);
			assertFalse(atom.boundObject);
			assertTrue(atom.equalityCheck);
			assertSame(atom.subjectIndex, atom.objectIndex);
			assertNotSame(atom.subjectIndex, atom.predicateIndex);
			assertNotSame(atom.objectIndex, atom.predicateIndex);
		} catch (IOException e) {
			fail("the query should have been parsed");
		}
	}
	
	
	@Test
	public void testBoundTerms() {
		String queryText = "SELECT ?X WHERE { ?X <p> ?Y . ?X <p> ?Z .  <b> <p> ?Y .}";
		try {
			SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
			Atom atom = query.m_atoms[0];
			assertFalse(atom.boundSubject);
			assertFalse(atom.boundObject);
			assertFalse(atom.equalityCheck);
			
			atom = query.m_atoms[1];
			assertTrue(atom.boundSubject);
			assertFalse(atom.boundObject);
			assertFalse(atom.equalityCheck);
			
			atom = query.m_atoms[2];
			assertTrue(atom.boundSubject);
			assertTrue(atom.boundObject);
			assertFalse(atom.equalityCheck);
			
		} catch (IOException e) {
			fail("the query should have been parsed");
		}
	}
	
	@Test
	public void testYAGO() {
		for (int queryID = 1; queryID <= 6; queryID++) {
			Prefixes prefixes = new Prefixes();
			prefixes.declareSemanticWebPrefixes();
			String queryFile = "/Volumes/RDFdata/Yago/queries/sparql/" + "query" + queryID + ".sparql";
			try {
				String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
				new SPARQLQuery(queryText, new Dictionary(), prefixes);		
			} catch (Exception e) {
				e.printStackTrace();
				fail("query " + queryID + " should have been parsed");
				
			}
		}	
	}
	
	
	
	@Test
	public void testSimpleDBLP() {
		File dir = new File("/Volumes/RDFdata/DBLP/queries/sparql/simple/");
		for (File f : dir.listFiles()) {
			if (f.getName().endsWith(".sparql")) {
				try {
					System.out.println(f.getName());
					System.out.println(new SPARQLQuery(f, new Dictionary(), new Prefixes()));		
				} catch (Exception e) {
					e.printStackTrace();
					fail("query " + f.getName() + " should have been parsed");
					
				}
			}
		}
	}
	
	@Test
	public void testLUBM() {
		for (int queryID = 1; queryID <= 16; queryID++) {
			Prefixes prefixes = new Prefixes();
			prefixes.declareSemanticWebPrefixes();
			String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/" + "query" + queryID + ".sparql";
			try {
				String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
				new SPARQLQuery(queryText, new Dictionary(), prefixes);		
			} catch (IOException e) {
				e.printStackTrace();
				fail("query " + queryID + " should have been parsed");
				
			}
		}	
	}

}
