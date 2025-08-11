package utils;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import config.ConfigReader;
import groovy.transform.stc.POJO;
import org.bson.Document;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MongoUtils {

    private static final String HOST = ConfigReader.get("mongo.host");
    private static final String PORT = ConfigReader.get("mongo.port");
    private static final String DB_NAME = ConfigReader.get("mongo.database");

    private static final String CONNECTION_STRING = "mongodb://" + HOST + ":" + PORT;
    private static MongoClient mongoClient = MongoClients.create(CONNECTION_STRING);
    private static MongoDatabase database = mongoClient.getDatabase(DB_NAME);


    //Get Page Element Locator
    public static Map<String, String> getPageElements(String pageName) {
        MongoCollection<Document> collection = database.getCollection("pageElements");
        Document doc = collection.find(Filters.eq("page","pageName")).first();
        Map<String, String> elements = new HashMap<>();
        if(doc != null) {
            List<Document> elementList = (List<Document>) doc.get("elements");
            for (Document el : elementList) {
                elements.put(el.getString("name"), el.get("locator", Document.class).toJson());

            }
        }
        return  elements;


    }

    //📦 Get Promo Codes
    public static Object[][] getPromoCodesFromDB() {
        MongoCollection<Document> collection = database.getCollection("promoCodes");
        FindIterable<Document> docs = collection.find();
        List<Object[]> data = new ArrayList<>();
        for (Document doc : docs) {
            data.add(new Object[]{doc.getString("code")});
        }
        return data.toArray(new Object[0][]);
    }

    // 🧪 Get Test Data for Scenario
    public static Map<String, Object> getTestData(String scenarioName) {
        MongoCollection<Document> collection = database.getCollection("testData");
        Document doc = collection.find(Filters.eq("scenario", scenarioName)).first();
        return doc != null ? doc : new HashMap<>();
    }

    // 📄 Get API Test Data from JSON
    public static String getApiPayload(String endpointName) {
        MongoCollection<Document> collection = database.getCollection("apiPayloads");
        Document doc = collection.find(Filters.eq("endpoint", endpointName)).first();
        return doc != null ? doc.getString("payload") : "";
    }

    // 🧬 Map Test Case to Scenario
    public static String getScenarioForTestCase(String testCaseId) {
        MongoCollection<Document> collection = database.getCollection("testMappings");
        Document doc = collection.find(Filters.eq("testCaseId", testCaseId)).first();
        return doc != null ? doc.getString("scenario") : "";
    }
}





