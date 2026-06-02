package com.brunomanso.albion.model;

public enum City {

    BRECILIEN("Brecilien"),
    BRIDGEWATCH("Bridgewatch"),
    CAERLEON("Caerleon"),
    FORT_STERLING("Fort Sterling"),
    LYMHURST("Lymhurst"),
    MARTLOCK("Martlock"),
    THETFORD("Thetford");

    private final String apiName;

    City(String apiName){
        this.apiName = apiName;
    }

    public String getApiName(){
        return apiName;
    }
}
