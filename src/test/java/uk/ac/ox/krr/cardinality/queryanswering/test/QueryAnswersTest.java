package uk.ac.ox.krr.cardinality.queryanswering.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.BeforeClass;
import org.junit.Test;

import uk.ac.ox.krr.cardinality.queryanswering.model.SPARQLQuery;
import uk.ac.ox.krr.cardinality.queryanswering.reasoner.Reasoner;
import uk.ac.ox.krr.cardinality.queryanswering.util.Prefixes;
import uk.ac.ox.krr.cardinality.summarisation.model.Summary;
import uk.ac.ox.krr.cardinality.util.Dictionary;
import uk.ac.ox.krr.cardinality.util.Importer;


public class QueryAnswersTest {
	
	private static Summary summary;
	private static Reasoner reasoner;
	private static Dictionary dictionary;
	static double epsilon = 0.00000001;
	
	@BeforeClass 
	public static void setUpOnce() throws Exception  {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		dictionary = (Dictionary) result[0];
		summary = (Summary) result[1];
		reasoner = new Reasoner(summary);
	}

	@Test
	public void testLUBMStandard() throws Exception {
		int[] queries = new int[] {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16};
		double[] results = new double[] {4,0,6,34,719,7790,67,7790,208,4,224,15,1,5916,21489,1};
		try {
			for (int index =0; index < results.length; index++) {
				String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/standard/query" + queries[index] + ".sparql";
				String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
				Prefixes prefixes = new Prefixes();
				SPARQLQuery query = new SPARQLQuery(queryText, dictionary, prefixes);	
				assertEquals(results[index], reasoner.answer(query), epsilon);
			}
		} catch (IOException e) {
			e.printStackTrace();
			fail();
		}	
	}
	
	@Test
	public void testLUBMDifficult() throws Exception {
		int[] queries = new int[] {1,2,3,4,5,8,9,10,11,12,13,14,15};
		double[] results = new double[] {0,279,142,36194,111493,426415,0,1627,0,10,10,125,30};
		try {
			for (int index =0; index < results.length; index++) {
				String queryFile = "/Users/gstef/Documents/academia/data/LUBM/queries/sparql/difficult/query" + queries[index] + ".sparql";
				String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
				Prefixes prefixes = new Prefixes();
				SPARQLQuery query = new SPARQLQuery(queryText, dictionary, prefixes);
				assertEquals("fail " + index, results[index], reasoner.answer(query), epsilon);			
			}
		} catch (IOException e) {
			e.printStackTrace();
			fail();
		}	
	}
}
