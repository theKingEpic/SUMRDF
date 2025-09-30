package uk.ac.ox.krr.cardinality.queryanswering.test;

import java.io.IOException;

import org.junit.Assert;
import org.junit.Test;

import junit.framework.TestCase;
import uk.ac.ox.krr.cardinality.queryanswering.model.SPARQLQuery;
import uk.ac.ox.krr.cardinality.queryanswering.reasoner.SPARQLEvaluator.Partition;
import uk.ac.ox.krr.cardinality.queryanswering.reasoner.SPARQLEvaluator.PartitionBase;
import uk.ac.ox.krr.cardinality.queryanswering.util.Prefixes;
import uk.ac.ox.krr.cardinality.summarisation.model.Bucket;
import uk.ac.ox.krr.cardinality.util.Dictionary;


public class PartitionBaseTest extends TestCase {
	
	@Test
	public void testSimple() throws IOException {
		String queryText = "SELECT ?X WHERE { ?X <R> ?Y}";
		SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Assert.assertArrayEquals(new int[]{0}, gamma0.partition);
		assertNull(base.partitions.getNext(gamma0));
		assertTrue(gamma0.finerPartitions.isEmpty());
	}
	
	@Test
	public void testSimple2() throws IOException {
		String queryText = "SELECT ?X WHERE { ?X <R> ?X}";
		SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Assert.assertArrayEquals(new int[]{0}, gamma0.partition);
		assertNull(base.partitions.getNext(gamma0));
		assertTrue(gamma0.finerPartitions.isEmpty());
	}
	
	@Test
	public void testSimple3() throws IOException {
		String queryText = "SELECT ?X WHERE { <a> <R> ?X . <b> <R> ?Y . }";
		SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Assert.assertArrayEquals(new int[]{0,1}, gamma0.partition);
		assertNull(base.partitions.getNext(gamma0));
		assertTrue(gamma0.finerPartitions.isEmpty());
	}
	
	@Test
	public void testSimple4() throws IOException {
		String queryText = "SELECT ?X WHERE { <a> <R> ?X . <a> <R> ?Y . }";
		SPARQLQuery query = new SPARQLQuery(queryText, new Dictionary(), new Prefixes());
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Assert.assertArrayEquals(new int[]{0,1}, gamma0.partition);
		assertNotNull(base.partitions.getNext(gamma0));
		assertNotNull(gamma0.finerPartitions.get(0));
		Partition gamma1 = base.partitions.getNext(gamma0);
		Assert.assertArrayEquals(new int[]{0,0}, gamma1.partition);
		assertEquals(gamma1,gamma0.finerPartitions.get(0));
	}
	
	
	@Test
	public void testNonTauUnifiable() throws IOException {
		String queryText = "SELECT ?X WHERE { <a> <R> ?X . <a> <R> ?Y . }";
		Dictionary dict = new Dictionary();
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		Bucket[] tau = new Bucket[4];
		int x = query.resourcesToPositions.get(query.variableDictionary.getVariable("?X"));
		tau[x] = new Bucket(1, dict.getIRIReference("ciao1"));
		int y = query.resourcesToPositions.get(query.variableDictionary.getVariable("?Y"));
		tau[y] = new Bucket(2,  dict.getIRIReference("ciao2"));
		int a = query.resourcesToPositions.get(dict.getIRIReference("a"));
		tau[a] = new Bucket(3, dict.getIRIReference("a"));
		int r = query.resourcesToPositions.get(dict.getIRIReference("R"));
		tau[r] = new Bucket(4, dict.getIRIReference("R"));
		
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Partition gamma1 = base.partitions.getNext(gamma0);
		assertFalse(gamma1.isTauUnifiable(tau));
	}
	
	@Test
	public void testTauUnifiable() throws IOException {
		String queryText = "SELECT ?X WHERE { <a> <R> ?X . <a> <R> ?Y . }";
		Dictionary dict = new Dictionary();
		SPARQLQuery query = new SPARQLQuery(queryText, dict, new Prefixes());
		Bucket[] tau = new Bucket[4];
		int x = query.resourcesToPositions.get(query.variableDictionary.getVariable("?X"));
		tau[x] = new Bucket(1,  dict.getIRIReference("ciao"));
		int y = query.resourcesToPositions.get(query.variableDictionary.getVariable("?Y"));
		tau[y] = tau[x];
		int a = query.resourcesToPositions.get(dict.getIRIReference("a"));
		tau[a] = new Bucket(3,  dict.getIRIReference("a"));
		int r = query.resourcesToPositions.get(dict.getIRIReference("R"));
		tau[r] = new Bucket(4,  dict.getIRIReference("R"));
		
		PartitionBase base = new PartitionBase(query);
		Partition gamma0 = base.partitions.getHead();
		Partition gamma1 = base.partitions.getNext(gamma0);
		assertTrue(gamma1.isTauUnifiable(tau));
	}

	

}
