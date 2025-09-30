package uk.ac.ox.krr.cardinality.queryanswering.test;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({PartitionBaseTest.class, QueryAnswersTest.class, QueryParserTest.class, SubsitutionIteratorTest.class, TreeDecompositionLUBM.class, TreeDecompositionWatDiv.class})
public class QuerySuite {

}
