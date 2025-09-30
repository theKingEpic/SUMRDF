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

public class TreeDecompositionWatDiv {

	private static Reasoner reasoner;
	private static Dictionary dictionary;

	@BeforeClass 
	public static void setUpOnce() throws Exception  {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/watdiv/facts/1/watdiv-1.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		dictionary = (Dictionary) result[0];
		reasoner = new Reasoner(new ComplexTypedSummary((Summary)result[1], dictionary).getSummary());
	}

	@Test
	public void queryL1() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/linear/query1/";
		String[] names = {"L1-1", "L1-2", "L1-3", "L1-4", "L1-5", "L1-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryL2() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/linear/query2/";
		String[] names = {"L2-1", "L2-2", "L2-3", "L2-4", "L2-5", "L2-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryL3() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/linear/query3/";
		String[] names = {"L3-1", "L3-2", "L3-3", "L3-4", "L3-5", "L3-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryL4() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/linear/query4/";
		String[] names = {"L4-1", "L4-2", "L4-3", "L4-4", "L4-5", "L4-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryL5() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/linear/query5/";
		String[] names = {"L5-1", "L5-2", "L5-3", "L5-4", "L5-5", "L5-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryF1() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/fquery/query1/";
		String[] names = {"F1-1", "F1-2", "F1-3", "F1-4", "F1-5", "F1-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryF2() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/fquery/query2/";
		String[] names = {"F2-1", "F2-2", "F2-3", "F2-4", "F2-5", "F2-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryF3() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/fquery/query3/";
		String[] names = {"F3-1", "F3-2", "F3-3", "F3-4", "F3-5", "F3-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryF4() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/fquery/query4/";
		String[] names = {"F4-1", "F4-2", "F4-3", "F4-4", "F4-5", "F4-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryF5() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/fquery/query5/";
		String[] names = {"F5-1", "F5-2", "F5-3", "F5-4", "F5-5", "F5-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	
	@Test
	public void queryS1() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query1/";
		String[] names = {"S1-1", "S1-2", "S1-3", "S1-4", "S1-5", "S1-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryS2() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query2/";
		String[] names = {"S2-1", "S2-2", "S2-3", "S2-4", "S2-5", "S2-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryS3() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query3/";
		String[] names = {"S3-1", "S3-2", "S3-3", "S3-4", "S3-5"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	
	@Test
	public void queryS4() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query4/";
		String[] names = {"S4-1", "S4-2", "S4-3", "S4-4", "S4-5", "S4-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryS5() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query5/";
		String[] names = {"S5-1", "S5-2", "S5-3", "S5-4", "S5-5"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryS6() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query6/";
		String[] names = {"S6-1", "S6-2", "S6-3", "S6-4", "S6-5", "S6-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryS7() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/star/query7/";
		String[] names = {"S7-1", "S7-2", "S7-3", "S7-4", "S7-5", "S7-free"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryC1() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/cquery/query1/";
		String[] names = {"C1-1"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryC2() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/cquery/query2/";
		String[] names = {"C2-1"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
	
	@Test
	public void queryC3() throws Exception {
		String folder = "/Volumes/RDFdata/WatDiv/queries/sparql/cquery/query3/";
		String[] names = {"C3-1"};
		for (String name : names) {
			String queryFile = folder + name + ".xml";
			Prefixes prefixes = new Prefixes();
			UnificationFreeTD query = new UnificationFreeTD(queryFile, dictionary, prefixes);	
			double answerTree = reasoner.answer(query);

			queryFile = folder + name + ".sparql";
			String queryText = new String(Files.readAllBytes(Paths.get(queryFile)));
			SPARQLQuery query1 = new SPARQLQuery(queryText, dictionary, prefixes);	
			double answerSTD = reasoner.answer(query1);
			assertEquals(answerTree, answerSTD, 0.00001);
		}
	}
}
