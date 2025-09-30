package uk.ac.ox.krr.cardinality.queryanswering.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.eclipse.rdf4j.RDF4JException;
import org.junit.Test;

import uk.ac.ox.krr.cardinality.model.Resource;
import uk.ac.ox.krr.cardinality.summarisation.factory.minhash.MinHash;
import uk.ac.ox.krr.cardinality.summarisation.factory.minhash.MinHashConfiguration;
import uk.ac.ox.krr.cardinality.summarisation.factory.typed.ClassTypedSummary;
import uk.ac.ox.krr.cardinality.summarisation.factory.typed.ComplexTypedSummary;
import uk.ac.ox.krr.cardinality.summarisation.model.Bucket;
import uk.ac.ox.krr.cardinality.summarisation.model.Edge;
import uk.ac.ox.krr.cardinality.summarisation.model.Summary;
import uk.ac.ox.krr.cardinality.util.Dictionary;
import uk.ac.ox.krr.cardinality.util.Importer;

public class SummaryTest {

	@Test
	public void testClass() throws RDF4JException, FileNotFoundException, IOException {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl",
				"http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary inputSummary = (Summary) result[1];
		Summary classSummary = new ClassTypedSummary(inputSummary, dictionary).getSummary();
		test(inputSummary, classSummary, dictionary);
	}
	
	@Test
	public void testComplex() throws RDF4JException, FileNotFoundException, IOException {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl",
				"http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary inputSummary = (Summary) result[1];
		Summary complexSummary = new ComplexTypedSummary(inputSummary, dictionary).getSummary();
		test(inputSummary, complexSummary, dictionary);
	}
	
	@Test
	public void testMinHash() throws RDF4JException, FileNotFoundException, IOException {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl",
				"http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary inputSummary = (Summary) result[1];
		Summary minHashSummary = new MinHash(dictionary, inputSummary, new MinHashConfiguration() ).getSummary();
		test(inputSummary, minHashSummary, dictionary);
	}


	public void test(Summary inputSummary, Summary summary, Dictionary dictionary) {
		int totalSize = 0;
		Bucket schema = summary.schemaBuckets.getHead();
		while (schema != null) {
			totalSize += schema.size();
			assertTrue(schema.size() > 0);
			assertEquals(schema.size, schema.resources.size());
			schema = schema.nextBucket;
		}

		Bucket bucket = summary.buckets.getHead();
		while (bucket != null) {
			totalSize += bucket.size;
			assertTrue(bucket.size() > 0);
			assertEquals(bucket.size(), bucket.resources.size());
			bucket = bucket.nextBucket;
		}
		assertEquals(totalSize, inputSummary.numberOfBuckets());
		for (Resource r : dictionary) {
			assertNotNull(summary.getBucket(r));
		}
		totalSize = 0;
		for (Edge edge : summary) {
			assertTrue(edge.weight > 0);
			totalSize += edge.weight;
		}
		assertEquals(totalSize, inputSummary.multiplicity());
	}

}
