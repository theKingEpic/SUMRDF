package uk.ac.ox.krr.cardinality.queryanswering.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.Test;

import uk.ac.ox.krr.cardinality.model.Resource;
import uk.ac.ox.krr.cardinality.queryanswering.model.SPARQLQuery;
import uk.ac.ox.krr.cardinality.queryanswering.reasoner.Reasoner;
import uk.ac.ox.krr.cardinality.queryanswering.util.Prefixes;
import uk.ac.ox.krr.cardinality.summarisation.model.Summary;
import uk.ac.ox.krr.cardinality.util.Dictionary;
import uk.ac.ox.krr.cardinality.util.Importer;


public class SubsitutionIteratorTest {

	@Test
	public void testEmptyGraph() throws IOException {
		Dictionary dict = new Dictionary();
		Reasoner reasoner = new Reasoner(new Summary());
		String queryText = "SELECT ?X WHERE { ?X <p> ?Z .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(0.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testNonEmptyGraph() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		Reasoner reasoner = new Reasoner(summary);
		String queryText = "SELECT ?X WHERE { ?X <p> ?Z .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(1.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testNotEquality() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		Reasoner reasoner = new Reasoner(summary);
		String queryText = "SELECT ?X WHERE { ?X <p> ?X .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(0.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testEquality() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("a");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		Reasoner reasoner = new Reasoner(summary);

		String queryText = "SELECT ?X WHERE { ?X <p> ?X .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(1.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testConstantsBF() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		Reasoner reasoner = new Reasoner(summary);

		String queryText = "SELECT ?X WHERE { <a> <p> ?Z .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(1.0, reasoner.answer(query), 0.0);

	}

	@Test
	public void testConstantsFB() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		
		Reasoner reasoner = new Reasoner(summary);

		String queryText = "SELECT ?X WHERE { ?X <p> <b> .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(1.0,  reasoner.answer(query), 0.0);
	}


	@Test
	public void testConstantsBB() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		Reasoner reasoner = new Reasoner(summary);

		String queryText = "SELECT ?X WHERE { <a> <p> <b> .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(1.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testConstantsBBE() throws IOException {
		Dictionary dict = new Dictionary();
		Resource subject = dict.getIRIReference("a");
		Resource object = dict.getIRIReference("b");
		Summary summary = new Summary();
		summary.addDistinctEdge(subject, dict.getIRIReference("p"), object);
		
		Reasoner reasoner = new Reasoner(summary);
		String queryText = "SELECT ?X WHERE { <a> <p> <a> .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(0.0, reasoner.answer(query), 0.0);

	}


	@Test
	public void testTwoAtoms() throws IOException {
		Dictionary dict = new Dictionary();

		Resource subject1 = dict.getIRIReference("a");
		Resource object1 = dict.getIRIReference("b");
		Resource object2 = dict.getIRIReference("c");
		Resource object3 = dict.getIRIReference("d");

		Summary summary = new Summary();
		summary.addDistinctEdge(subject1, dict.getIRIReference("p"), object1);
		summary.addDistinctEdge(object1, dict.getIRIReference("s"), object2);
		summary.addDistinctEdge(object1, dict.getIRIReference("s"), object3);
		
		Reasoner reasoner = new Reasoner(summary);


		String queryText = "SELECT ?X WHERE { ?X <p> ?Y  . ?Y <s> ?Z  .}";
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		assertEquals(2.0, reasoner.answer(query), 0.0);
	}

	@Test
	public void testLUBM() throws Exception {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary summary = (Summary) result[1];
		Reasoner reasoner = new Reasoner(summary);
		int[] queries = new int[] {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16};
		int[] results = new int[] {4,0,6,34,719,7790,67,7790,208,4,224,15,1,5916,21489,1};
		try {
			for (int index =0; index < results.length; index++) {
				String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query" + queries[index] + ".sparql";
				String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
				Prefixes prefixes = new Prefixes();
				SPARQLQuery query = new SPARQLQuery(queryText, dictionary, prefixes);	
				assertEquals(results[index], reasoner.answer(query), 0.0);
			}
		} catch (IOException e) {
			e.printStackTrace();
			fail();
		}	
	}

}
