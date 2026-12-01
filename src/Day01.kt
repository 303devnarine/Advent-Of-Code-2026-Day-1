import java.io.File

fun main() {
    // take in list of data values
    val inputFile = File("src/input.txt")

    // create hashmap to track all values
    var hashmap = hashMapOf<Int, Int>()

    for (elem in inputFile.readLines()) {
        hashmap[elem.toInt()] = if (hashmap.containsKey(elem.toInt())) {
            hashmap[elem.toInt()]!!.plus(1)
        } else {
            1
        }
    }

    var mostCommonValues = arrayOf(0, 0, 0)
    var mostCommon: Array<Int> = arrayOf(0, 0, 0)

    for (key in hashmap.keys) {
        hashmap[key]?.let { if (it > mostCommonValues[0]) {
                                mostCommonValues[0] = it
                                mostCommon[0] = key
                      } else if (it > mostCommonValues[1]) {
                                mostCommonValues[1] = it
                                mostCommon[1] = key
                      } else if (it > mostCommonValues[2]) {
                                mostCommonValues[2] = it
                                mostCommon[2] = key
                      }
        }
    }

    println(hashmap.values)
    println(mostCommonValues.contentToString())
    println(mostCommon.contentToString())

    println(mostCommon[0] * mostCommon[1] * mostCommon[2])

}
