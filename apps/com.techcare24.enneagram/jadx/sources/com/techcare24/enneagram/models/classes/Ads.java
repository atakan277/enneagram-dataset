package com.techcare24.enneagram.models.classes;

import com.techcare24.enneagram.models.database.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ads {
    private Long apiId;
    private String bannerImage;
    private String date;
    private String description;
    private Long id;
    private boolean isActive;
    private String logo;
    private int order;
    private String title;
    private int type;
    private String url;

    public static ArrayList<Ads> parsingResponse(String response) {
        ArrayList<Ads> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(response).getJSONArray("values");
            if (jSONArray.length() > 0) {
                AppDatabase.getInstance().adsDAO().clearTable();
            }
            for (int i = 1; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                Ads ads = new Ads();
                ads.setApiId(Long.valueOf(jSONArray2.getLong(0)));
                ads.setOrder(jSONArray2.getInt(1));
                ads.setTitle(jSONArray2.getString(2));
                ads.setDescription(jSONArray2.getString(3));
                ads.setLogo(jSONArray2.getString(4));
                ads.setBannerImage(jSONArray2.getString(5));
                ads.setUrl(jSONArray2.getString(7));
                ads.setDate(jSONArray2.getString(8));
                ads.setActive(jSONArray2.getInt(9) > 0);
                ads.setType(jSONArray2.getInt(10));
                AppDatabase.getInstance().adsDAO().insert(ads);
                arrayList.add(ads);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getApiId() {
        return this.apiId;
    }

    public void setApiId(Long apiId) {
        this.apiId = apiId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getBannerImage() {
        return this.bannerImage;
    }

    public void setBannerImage(String bannerImage) {
        this.bannerImage = bannerImage;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
