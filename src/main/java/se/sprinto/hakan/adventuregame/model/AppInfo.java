package se.sprinto.hakan.adventuregame.model;

import java.io.*;
import java.util.Properties;

public class AppInfo {

    private static AppInfo appInfoInstance;
    private String author;
    private String version;


    private AppInfo(){

        loadProperties();

    }

    public static AppInfo getInstance(){
        if(appInfoInstance == null){
            appInfoInstance = new AppInfo();
        }
        return appInfoInstance;
    }

    private void loadProperties(){

        Properties prop = new Properties();

        try (FileInputStream fis = new FileInputStream("config.properties")){
            prop.load(fis);
            author = prop.getProperty("app.author");
            version = prop.getProperty("app.version");
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }



    public String getVersion() {
        return version;
    }

    public String getAuthor() {
        return author;
    }
}
