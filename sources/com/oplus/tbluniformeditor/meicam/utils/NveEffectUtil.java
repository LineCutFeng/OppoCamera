package com.oplus.tbluniformeditor.meicam.utils;

import com.meicam.effect.sdk.NvsEffect;
import com.oplus.tbluniformeditor.meicam.effect.NveContainer;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import java.util.List;

/* loaded from: classes12.dex */
public class NveEffectUtil {
    public static final String FILTER_BIN_SUFFIX = "bin";
    public static final String FILTER_LUT_SUFFIX = "mslut";
    public static final String FILTER_PACKAGE_SUFFIX = "videofx";
    public static final String FILTER_PNG_SUFFIX = "png";

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0072 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonItem> getAssetJsonItems(android.content.Context r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = com.oplus.aiunit.vision.aeb.f1896a
            r0 = 0
            if (r4 != 0) goto L_0x0006
            goto L_0x006b
        L_0x0006:
            boolean r1 = com.oplus.aiunit.vision.iyl.a(r6)
            if (r1 == 0) goto L_0x000d
            goto L_0x006b
        L_0x000d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: IOException -> 0x0053
            java.io.InputStream r4 = r4.open(r6)     // Catch: IOException -> 0x0053
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: all -> 0x0047
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0047
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: all -> 0x0047
            r2.<init>(r4, r3)     // Catch: all -> 0x0047
            r6.<init>(r2)     // Catch: all -> 0x0047
        L_0x0026:
            java.lang.String r2 = r6.readLine()     // Catch: all -> 0x003d
            if (r2 == 0) goto L_0x0030
            r1.append(r2)     // Catch: all -> 0x003d
            goto L_0x0026
        L_0x0030:
            r6.close()     // Catch: all -> 0x0047
            if (r4 == 0) goto L_0x0038
            r4.close()     // Catch: IOException -> 0x0053
        L_0x0038:
            java.lang.String r4 = r1.toString()
            goto L_0x006c
        L_0x003d:
            r1 = move-exception
            r6.close()     // Catch: all -> 0x0042
            goto L_0x0046
        L_0x0042:
            r6 = move-exception
            r1.addSuppressed(r6)     // Catch: all -> 0x0047
        L_0x0046:
            throw r1     // Catch: all -> 0x0047
        L_0x0047:
            r6 = move-exception
            if (r4 == 0) goto L_0x0052
            r4.close()     // Catch: all -> 0x004e
            goto L_0x0052
        L_0x004e:
            r4 = move-exception
            r6.addSuppressed(r4)     // Catch: IOException -> 0x0053
        L_0x0052:
            throw r6     // Catch: IOException -> 0x0053
        L_0x0053:
            r4 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "[readAssetJsonFile] fail: "
            r6.<init>(r1)
            java.lang.String r4 = r4.getMessage()
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.String r6 = com.oplus.aiunit.vision.aeb.f1896a
            com.oplus.aiunit.vision.cj0.f(r6, r4, r0)
        L_0x006b:
            r4 = r0
        L_0x006c:
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto L_0x0073
            return r0
        L_0x0073:
            com.google.gson.Gson r6 = com.oplus.aiunit.vision.aeb.b
            java.lang.Class<com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonFile> r0 = com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonFile.class
            java.lang.Object r4 = r6.fromJson(r4, r0)
            com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonFile r4 = (com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonFile) r4
            java.util.ArrayList r4 = r4.getFxAssetList()
            java.util.Iterator r6 = r4.iterator()
        L_0x0085:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00b1
            java.lang.Object r0 = r6.next()
            com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonItem r0 = (com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonItem) r0
            java.lang.String r1 = r0.getFxPath()
            if (r1 == 0) goto L_0x0085
            java.lang.String r1 = "assets:/"
            java.lang.StringBuilder r1 = com.oplus.aiunit.vision.hbd.b(r1, r5)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = r0.getFxPath()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.setFxPath(r1)
            goto L_0x0085
        L_0x00b1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil.getAssetJsonItems(android.content.Context, java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public static NvsEffect[] getEffectArrays(List<NveFx> list) {
        NvsEffect[] nvsEffectArr = new NvsEffect[list.size()];
        for (int i = 0; i < list.size(); i++) {
            NveFx nveFx = list.get(i);
            if (nveFx != null) {
                nvsEffectArr[i] = nveFx.getEffect();
            }
        }
        return nvsEffectArr;
    }

    public static NvsEffect getNvsEffect(NveFx nveFx) {
        if (nveFx != null) {
            return nveFx.getEffect();
        }
        return null;
    }

    public static List<NveFx> getRemoveEffectList(NveContainer nveContainer) {
        if (nveContainer != null) {
            return nveContainer.getRemoveEffectsList();
        }
        return null;
    }

    public static List<NveFx> getSortEffectList(NveContainer nveContainer) {
        if (nveContainer != null) {
            return nveContainer.getSortEffectsList();
        }
        return null;
    }
}
