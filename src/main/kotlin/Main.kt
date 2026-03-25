import khttp.responses.Response
import org.json.JSONObject
import org.yaml.snakeyaml.Yaml
import org.jsoup.Jsoup
import org.jsoup.parser.Parser as JsoupParser

interface Parser {
    fun parse(text: String): Map<String, Any>
}

class JsonParser : Parser {
    override fun parse(text: String): Map<String, Any> {

        val jsonObject = JSONObject(text)
        val resultMap = mutableMapOf<String, Any>()

        val keys = jsonObject.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            val value = jsonObject.get(key)
            resultMap[key] = value
        }

        return resultMap
    }
}

class XmlParser : Parser {
    override fun parse(text: String): Map<String, Any> {

        val xmlObject = Jsoup.parse(text, "", JsoupParser.xmlParser())
        val resultMap = mutableMapOf<String, Any>()

        for (element in xmlObject.allElements) {
            if (element.childrenSize() == 0)
                resultMap[element.tagName()] = element.text()
        }

        return resultMap
    }
}

class YamlParser : Parser {
    override fun parse(text: String): Map<String, Any> {

        val yamlObject = Yaml()
        val result = yamlObject.load<Map<String, Any>>(text)

        return result
    }
}

class Crawler(private val url: String) {
    fun getResource(): Response {
        println("Facem request la: $url")
        return khttp.get(url)
    }

    fun processContent(contentType: String) {
        val response = getResource()
        val responseText = response.text

        val parser: Parser = when (contentType.uppercase()) {
            "JSON" -> JsonParser()
            "XML" -> XmlParser()
            "YAML" -> YamlParser()
            else -> {
                return
            }
        }

        val resultMap = parser.parse(responseText)
        println("Rezultat extras: $resultMap")
    }
}

fun main() {
    val url = "https://dummyjson.com/carts/1";
    val jsonCrawler = Crawler(url)
    jsonCrawler.processContent("Json")

    val xmlCrawler = Crawler("https://www.w3schools.com/xml/simple.xml")
    xmlCrawler.processContent("XML")

    val yamlCrawler = Crawler("https://raw.githubusercontent.com/kubernetes/website/main/content/en/examples/pods/simple-pod.yaml")
    yamlCrawler.processContent("YAML")
}