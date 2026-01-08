package com.meicam.themehelper;

import android.content.Context;
import android.media.ExifInterface;
import android.util.Log;
import com.oplus.aiunit.vision.eq;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class NvsParseHelper {
    private static final String TAG = "NvsParseHelper";

    public static NvsMusicPointDesc GetDescFromJsonObject(JSONObject jSONObject) {
        NvsMusicPointDesc nvsMusicPointDesc = new NvsMusicPointDesc();
        nvsMusicPointDesc.cutPoint = jSONObject.getInt("cutPoint");
        nvsMusicPointDesc.transLen = jSONObject.getInt("transLen");
        JSONArray jSONArray = jSONObject.getJSONArray("transName");
        for (int i = 0; i < jSONArray.length(); i++) {
            nvsMusicPointDesc.transNames.add(jSONArray.getJSONObject(i).getString("id"));
        }
        return nvsMusicPointDesc;
    }

    public static NvsMusicFileDesc GetMusicFileFromJsonObject(JSONObject jSONObject, String str) {
        JSONException e;
        NvsMusicFileDesc nvsMusicFileDesc = null;
        try {
            NvsMusicFileDesc nvsMusicFileDesc2 = new NvsMusicFileDesc();
            try {
                nvsMusicFileDesc2.id = jSONObject.getString("id");
                nvsMusicFileDesc2.jsonFile = str + "/" + nvsMusicFileDesc2.id + ".json";
                nvsMusicFileDesc2.displayName = jSONObject.getString("name");
                String string = jSONObject.getString("music suffix");
                nvsMusicFileDesc2.musicFile = str + "/" + nvsMusicFileDesc2.id + string;
                return nvsMusicFileDesc2;
            } catch (JSONException e2) {
                e = e2;
                nvsMusicFileDesc = nvsMusicFileDesc2;
                e.printStackTrace();
                return nvsMusicFileDesc;
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }

    public static long getFileLastTime(String str) {
        ExifInterface exifInterface;
        String attribute;
        Date date = null;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException e) {
            e.printStackTrace();
            exifInterface = null;
        }
        if (!(exifInterface == null || (attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_DATETIME)) == null)) {
            try {
                date = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").parse(attribute);
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
            if (date != null) {
                return date.getTime();
            }
            try {
                return new SimpleDateFormat(TimeUtil.FULL_FORMAT).parse(attribute).getTime();
            } catch (ParseException e3) {
                e3.printStackTrace();
            }
        }
        try {
            return new File(str).lastModified();
        } catch (Exception e4) {
            e4.printStackTrace();
            return 0;
        }
    }

    public static ArrayList<NvsMusicFileDesc> readMusicFileList(Context context, String str) {
        String readJson = Utils.readJson(eq.a(str, "/info.json"), context.getAssets());
        if (readJson == null) {
            Log.d(TAG, "read music info json error!");
            return null;
        }
        ArrayList<NvsMusicFileDesc> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(readJson).getJSONArray("musicfiles");
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(GetMusicFileFromJsonObject(jSONArray.getJSONObject(i), str));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static ArrayList<NvsMusicPointDesc> readMusicPoint(String str) {
        ArrayList<NvsMusicPointDesc> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("points");
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    arrayList.add(GetDescFromJsonObject(jSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void sortFileByModifyTime(ArrayList<NvsImageFileDesc> arrayList) {
        Collections.sort(arrayList, new Comparator<NvsImageFileDesc>() { // from class: com.meicam.themehelper.NvsParseHelper.1
            public int compare(NvsImageFileDesc nvsImageFileDesc, NvsImageFileDesc nvsImageFileDesc2) {
                if (nvsImageFileDesc.fileLastTime < 0) {
                    nvsImageFileDesc.fileLastTime = NvsParseHelper.getFileLastTime(nvsImageFileDesc.filePath);
                }
                if (nvsImageFileDesc2.fileLastTime < 0) {
                    nvsImageFileDesc2.fileLastTime = NvsParseHelper.getFileLastTime(nvsImageFileDesc2.filePath);
                }
                return Long.compare(nvsImageFileDesc.fileLastTime, nvsImageFileDesc2.fileLastTime);
            }
        });
    }

    public static void sortFileByName(ArrayList<NvsImageFileDesc> arrayList) {
        Collections.sort(arrayList, new Comparator<NvsImageFileDesc>() { // from class: com.meicam.themehelper.NvsParseHelper.2
            public int compare(NvsImageFileDesc nvsImageFileDesc, NvsImageFileDesc nvsImageFileDesc2) {
                return nvsImageFileDesc2.filePath.compareTo(nvsImageFileDesc.filePath);
            }
        });
    }

    public static void sortFileByScore(ArrayList<NvsImageFileDesc> arrayList) {
        Collections.sort(arrayList, new Comparator<NvsImageFileDesc>() { // from class: com.meicam.themehelper.NvsParseHelper.3
            public int compare(NvsImageFileDesc nvsImageFileDesc, NvsImageFileDesc nvsImageFileDesc2) {
                return Float.compare(nvsImageFileDesc.score, nvsImageFileDesc2.score);
            }
        });
    }
}
