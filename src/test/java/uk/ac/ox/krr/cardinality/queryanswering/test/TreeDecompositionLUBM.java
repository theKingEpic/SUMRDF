package uk.ac.ox.krr.cardinality.queryanswering.test;

import static org.junit.Assert.assertEquals;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.BeforeClass;
import org.junit.Test;

import uk.ac.ox.krr.cardinality.queryanswering.model.SPARQLQuery;
import uk.ac.ox.krr.cardinality.queryanswering.model.UnificationFreeTD;
import uk.ac.ox.krr.cardinality.queryanswering.reasoner.Reasoner;
import uk.ac.ox.krr.cardinality.queryanswering.util.Prefixes;
import uk.ac.ox.krr.cardinality.summarisation.factory.typed.ComplexTypedSummary;
import uk.ac.ox.krr.cardinality.summarisation.model.Summary;
import uk.ac.ox.krr.cardinality.util.Dictionary;
import uk.ac.ox.krr.cardinality.util.Importer;

public class TreeDecompositionLUBM {
	
	private static Summary summary;
	private static Dictionary dictionary;
	private static Reasoner reasoner;
	
	@BeforeClass 
	public static void setUpOnce() throws Exception  {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		dictionary = (Dictionary) result[0];
		summary = new ComplexTypedSummary((Summary) result[1], dictionary).getSummary();
		reasoner = new Reasoner(summary);
	}
	
	@Test
	public void query1() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query1.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query1.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(query1);
		assertEquals(answerTree, answerSTD, 0.00001);
	}
	
	@Test
	public void query2() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query2.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);

		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query2.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery query2 = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(query2);
		
		assertEquals(answerTree, answerSTD, 0.00001);

		
	}
	
	@Test
	public void query3() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query3.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query3.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery query3 = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(query3);
		assertEquals(answerTree, answerSTD, 0.00001);
	}
	
	@Test
	public void query4() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query4.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);

		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query4.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	
	@Test
	public void query5() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query5.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query5.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	@Test
	public void query6() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query6.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query6.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	
	@Test
	public void query7() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query7.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query7.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	@Test
	public void query8() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query8.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query8.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	
	@Test
	public void query9() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query9.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query9.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	
	@Test
	public void query10() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query10.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);

		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query10.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	@Test
	public void query11() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query11.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query11.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	@Test
	public void query12() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query12.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query12.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	

	@Test
	public void query13() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query13.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query13.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	
	
	@Test
	public void query14() throws Exception {
		String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query14.xml";
		Prefixes prefixes = new Prefixes();
		UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
		double answerTree = reasoner.answer(query);
		
		queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query14.sparql";
		String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
		SPARQLQuery stdQuery = new SPARQLQuery(queryText, dictionary, prefixes);	
		double answerSTD = reasoner.answer(stdQuery);
		assertEquals(answerTree, answerSTD, 0.00001);
	}	

}
