import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._

object Main {
    def main(args: Array[String]): Unit = {
        val spark = SparkSession.builder()
            .appName("Movie Rating")
            .master("local[*]")
            .getOrCreate()

        println("Spark started.")

        val df = spark.read
            .option("header", "true")
            .option("inferSchema", "true")
            .csv("src/main/resources/movie_metadata_5000.csv")

        df.show(5)

        val stats = computeAnalysis(df)
        stats.show()

        spark.stop()
    }

    def computeMean(df: DataFrame): Double = {
        df.select(mean("imdb_score")).first().getDouble(0)
    }

    def computeStd(df: DataFrame): Double = {
        df.select(stddev("imdb_score")).first().getDouble(0)
    }

    def computeAnalysis(df: DataFrame): DataFrame = {
        import df.sparkSession.implicits._
        Seq((
            computeMean(df),
            computeStd(df)
        )).toDF("mean_rating", "stddev_rating")
    }
}