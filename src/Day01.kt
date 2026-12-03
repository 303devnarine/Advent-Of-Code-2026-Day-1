import java.io.File

fun main() {
    // take in list of data values
    val inputFile = File("src/input.txt")

    // create hashmap to track all values
    var hashmap = hashMapOf<Int, Int>()

    // populate hashmap
    for (elem in inputFile.readLines()) {
        hashmap[elem.toInt()] = if (hashmap.containsKey(elem.toInt())) {
            hashmap[elem.toInt()]!!.plus(1)
        } else {
            1
        }
    }

    // arrays to track most common (and hashed values based on most common)
    var mostCommonValues = arrayOf(Int.MIN_VALUE, Int.MIN_VALUE, Int.MIN_VALUE)
    var mostCommon: Array<Int> = arrayOf(Int.MIN_VALUE, Int.MIN_VALUE, Int.MIN_VALUE)

    // iterates through hashmap to find 3 most common
    for (key in hashmap.keys) {
        hashmap[key]?.let { if (it > mostCommonValues[0]) {
                // moves down 2nd most to 3rd most
                mostCommonValues[2] = mostCommonValues[1]
                mostCommon[2] = mostCommon[1]

                // moves down 1st most to 2nd most
                mostCommonValues[1] = mostCommonValues[0]
                mostCommon[1] = mostCommon[0]

                // sets new most common
                mostCommonValues[0] = it
                mostCommon[0] = key
            } else if (it > mostCommonValues[1]) {
                // moves down 2nd most to 3rd most
                mostCommonValues[2] = mostCommonValues[1]
                mostCommon[2] = mostCommon[1]

                // sets new 2nd most common
                mostCommonValues[1] = it
                mostCommon[1] = key
            } else if (it > mostCommonValues[2]) {
                // sets new 3rd most common
                mostCommonValues[2] = it
                mostCommon[2] = key
            }
        }
    }

    // printing out results (for self)
    println(hashmap)
    println(hashmap.entries.sortedBy({ it.value }).reversed())
    println(mostCommonValues.contentToString())
    println(mostCommon.contentToString())

    // "What do you get if you multiply together the three IDs which appear most often?"
    println(mostCommon[0] * mostCommon[1] * mostCommon[2])

    /* PART 2 */

    // arrays to track least common (and hashed values based on least common)
    var leastCommonValues = arrayOf(Int.MAX_VALUE, Int.MAX_VALUE, Int.MAX_VALUE)
    var leastCommon: Array<Int> = arrayOf(Int.MAX_VALUE, Int.MAX_VALUE, Int.MAX_VALUE)

    // iterates through hashmap to find 3 least common
    for (key in hashmap.keys) {
        hashmap[key]?.let { if (it < leastCommonValues[0]) {
                // moves down 2nd least to 3rd least
                leastCommonValues[2] = leastCommonValues[1]
                leastCommon[2] = leastCommon[1]

                // moves down 1st least to 2nd least
                leastCommonValues[1] = leastCommonValues[0]
                leastCommon[1] = leastCommon[0]

                // sets new least common
                leastCommonValues[0] = it
                leastCommon[0] = key
            } else if (it < leastCommonValues[1]) {
                // moves down 2nd least to 3rd least
                leastCommonValues[2] = leastCommonValues[1]
                leastCommon[2] = leastCommon[1]

                // sets new 2nd least common
                leastCommonValues[1] = it
                leastCommon[1] = key
            } else if (it < leastCommonValues[2]) {
                // sets new 3rd least common
                leastCommonValues[2] = it
                leastCommon[2] = key
            }
        }
    }

    // printing out results (for self)
    println(hashmap.entries.sortedBy({ it.value }))
    println(leastCommonValues.contentToString())
    println(leastCommon.contentToString())

    // "What do you get if you multiply together the three IDs which appear least often?"
    println(leastCommon[0] * leastCommon[1] * leastCommon[2])
}
