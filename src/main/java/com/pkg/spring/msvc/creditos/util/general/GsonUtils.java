package com.pkg.spring.msvc.creditos.util.general;

import com.google.gson.Gson;

public class GsonUtils {

    private GsonUtils() {

    }

    public static String serializae(Object obj) {
        Gson gson = new Gson();
        return gson.toJson(obj);
    }

    public static <D> D toObject(String json, Class<D>dClass) {
        Gson gson = new Gson();
        return gson.fromJson(json, dClass);
    }

    public static <D> D toObject(Object src, Class<D>dClass) {
        Gson gson = new Gson();
        String srcJson = gson.toJson(src);
        return gson.fromJson(srcJson, dClass);
    }
}
