package uk.ac.ox.krr.cardinality.queryanswering.test;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

import org.junit.Test;

import junit.framework.TestCase;
import uk.ac.ox.krr.cardinality.model.DoublyLinkedList;
import uk.ac.ox.krr.cardinality.model.Resource;
import uk.ac.ox.krr.cardinality.summarisation.factory.minhash.MinHash;
import uk.ac.ox.krr.cardinality.summarisation.factory.minhash.MinHashConfiguration;
import uk.ac.ox.krr.cardinality.summarisation.factory.typed.ClassTypedSummary;
import uk.ac.ox.krr.cardinality.summarisation.factory.typed.ComplexTypedSummary;
import uk.ac.ox.krr.cardinality.summarisation.model.Bucket;
import uk.ac.ox.krr.cardinality.summarisation.model.Summary;
import uk.ac.ox.krr.cardinality.util.Dictionary;
import uk.ac.ox.krr.cardinality.util.Importer;

public class ExternaliserTest extends TestCase {
	
	
	private static final String SUMMARY_FILE = "src/test/resources/test1.obj";

	@Test
	public void testInputGraph() throws Exception {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Summary summary = (Summary) result[1];
		ObjectOutputStream ous = new ObjectOutputStream(new FileOutputStream(SUMMARY_FILE));
		summary.writeExternal(ous);
		ous.close();
		Summary readSummary = Summary.read(SUMMARY_FILE);
		equals(summary, readSummary);
		
	}
	
	@Test
	public void testComplexTyped() throws Exception {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary summary = new ComplexTypedSummary((Summary) result[1], dictionary).getSummary();
		ObjectOutputStream ous = new ObjectOutputStream(new FileOutputStream(SUMMARY_FILE));
		summary.writeExternal(ous);
		ous.close();
		Summary readSummary = Summary.read(SUMMARY_FILE);
		equals(summary, readSummary);
	}
	
	@Test
	public void testClassTyped() throws Exception {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary summary = new ClassTypedSummary((Summary) result[1], dictionary).getSummary();
		ObjectOutputStream ous = new ObjectOutputStream(new FileOutputStream(SUMMARY_FILE));
		summary.writeExternal(ous);
		ous.close();
		Summary readSummary = Summary.read(SUMMARY_FILE);
		equals(summary, readSummary);
	}
	
	@Test
	public void testMinHash() throws Exception {
		Object[] result = Importer.readGraph("/Users/gstef/Documents/academia/data/LUBM/facts/LUBM-001-mat.ttl", "http://swat.cse.lehigh.edu/onto/univ-bench.owl");
		Dictionary dictionary = (Dictionary) result[0];
		Summary summary = new MinHash( dictionary,(Summary) result[1], new MinHashConfiguration()).getSummary();
		ObjectOutputStream ous = new ObjectOutputStream(new FileOutputStream(SUMMARY_FILE));
		summary.writeExternal(ous);
		ous.close();
		Summary readSummary = Summary.read(SUMMARY_FILE);
		equals(summary, readSummary);
	}
	
	protected void equals(Summary s1, Summary s2) {
		assertTrue(equals(s1.schemaBuckets, s2.schemaBuckets));
		assertTrue(equals(s1.buckets, s2.buckets));
		assertTrue(checkMappings(s1, s2));
	}
	
	protected boolean equals(DoublyLinkedList<Bucket> list1, DoublyLinkedList<Bucket> list2) {
		Bucket bucket1 = list1.getHead();
		Bucket bucket2 = list2.getHead();
		while (bucket1 != null && bucket2 != null) {
			if (!bucket1.deepEquals(bucket2) )
				return false;
			bucket1 = bucket1.nextBucket;
			bucket2 = bucket2.nextBucket;
		}
		if (bucket1 != null || bucket2 != null)
			return false;
		
		return true;
	}
	
	protected boolean checkMappings(Summary s1, Summary s2) {
		Bucket schema = s1.schemaBuckets.getHead();
		while (schema != null) {
			Bucket b1 = s1.getBucket(schema.getFirst());
			Bucket b2 = s2.getBucket(schema.getFirst());
			assertTrue(b1.equals(b2));
			schema = schema.nextBucket;
		}
		
		Bucket bucket = s2.buckets.getHead();
		while (bucket != null) {
			Resource r = bucket.getFirst();
			while (r != null) {
				assertTrue(s1.getBucket(r).equals(s2.getBucket(r)));
				r = r.nextInBucket;
			}
			bucket = bucket.nextBucket;
		}
		return true;
	}
	

}
