package com.utu.demo.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.boot.configurationprocessor.json.JSONObject;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class JsonToMap {
    private final static Logger logger = LoggerFactory.getLogger(JsonToMap.class);

    public static Map result(String req) throws JSONException {
        System.out.println("<<<<<<<<<<<"+req);
        JSONObject json = new JSONObject(req);
        Map<String,Object> map=new HashMap<String, Object>();
        Iterator it = json.keys();
        while (it.hasNext()) {
            String key = (String) it.next();
            Object value = json.get(key);
            map.put(key, value);
        }

        JSONObject json2 = new JSONObject(map.get("data").toString());
        Map<String,Object> map2=new HashMap<String, Object>();
        Iterator it2 = json2.keys();
        while (it2.hasNext()) {
            String key2 = (String) it2.next();
            Object value2 = json2.get(key2);

            map2.put(key2, value2);
        }
        return map2;
    }


}
