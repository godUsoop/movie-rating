import org.scalatest.funsuite.AnyFunSuite
import org.apache.spark.sql.{SparkSession, DataFrame}

class MainTest extends AnyFunSuite {
    val spark = SparkSession.builder()
        .appName("MovieAnalysisTest")
        .master("local[*]")
        .getOrCreate()

    import spark.implicits._

    test("computeStats should correctly compute mean and stddev") {
        val testDF = Seq(
            7.0,
            5.0,
            9.0
        ).toDF("imdb_score")

        val resultDF: DataFrame = Main.computeAnalysis(testDF)

        val row = resultDF.head()

        val meanVal = row.getAs[Double]("mean_rating")
        val stdVal  = row.getAs[Double]("stddev_rating")

        assert(meanVal == 7.0)

        assert(stdVal == 2.0)

    }
}