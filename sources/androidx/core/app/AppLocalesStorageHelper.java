package androidx.core.app;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class AppLocalesStorageHelper {
    static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    static final boolean DEBUG = false;
    static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    static final String LOCALE_RECORD_FILE_TAG = "locales";
    static final String TAG = "AppLocalesStorageHelper";
    private static final Object sAppLocaleStorageSync = new Object();

    private AppLocalesStorageHelper() {
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "<parameter1>" is null
        	at java.base/java.util.BitSet.or(Unknown Source)
        	at jadx.core.utils.BlockUtils.lambda$getPathCross$3(BlockUtils.java:689)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:689)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:728)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1037)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static void persistLocales(@androidx.annotation.NonNull android.content.Context r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            java.lang.Object r0 = androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch: all -> 0x0069
            if (r1 == 0) goto L_0x0012
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch: all -> 0x0069
            monitor-exit(r0)     // Catch: all -> 0x0069
            return
        L_0x0012:
            r1 = 0
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileOutputStream r5 = r5.openFileOutput(r2, r1)     // Catch: FileNotFoundException -> 0x0055, all -> 0x0069
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: all -> 0x0069
            r2 = 0
            r1.setOutput(r5, r2)     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: Exception -> 0x0042, all -> 0x0040
            r1.startDocument(r3, r4)     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch: Exception -> 0x0042, all -> 0x0040
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch: Exception -> 0x0042, all -> 0x0040
            r1.endDocument()     // Catch: Exception -> 0x0042, all -> 0x0040
            if (r5 == 0) goto L_0x004d
        L_0x003c:
            r5.close()     // Catch: IOException -> 0x004d, all -> 0x0069
            goto L_0x004d
        L_0x0040:
            r6 = move-exception
            goto L_0x004f
        L_0x0042:
            r6 = move-exception
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales in storage "
            android.util.Log.w(r1, r2, r6)     // Catch: all -> 0x0040
            if (r5 == 0) goto L_0x004d
            goto L_0x003c
        L_0x004d:
            monitor-exit(r0)     // Catch: all -> 0x0069
            return
        L_0x004f:
            if (r5 == 0) goto L_0x0054
            r5.close()     // Catch: IOException -> 0x0054, all -> 0x0069
        L_0x0054:
            throw r6     // Catch: all -> 0x0069
        L_0x0055:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Storing App Locales : FileNotFoundException: Cannot open file %s for writing "
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: all -> 0x0069
            java.lang.String r3 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2[r1] = r3     // Catch: all -> 0x0069
            java.lang.String r6 = java.lang.String.format(r6, r2)     // Catch: all -> 0x0069
            android.util.Log.w(r5, r6)     // Catch: all -> 0x0069
            monitor-exit(r0)     // Catch: all -> 0x0069
            return
        L_0x0069:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0069
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppLocalesStorageHelper.persistLocales(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "<parameter1>" is null
        	at java.base/java.util.BitSet.or(Unknown Source)
        	at jadx.core.utils.BlockUtils.lambda$getPathCross$3(BlockUtils.java:689)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:689)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:728)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1037)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @androidx.annotation.NonNull
    public static java.lang.String readLocales(@androidx.annotation.NonNull android.content.Context r8) {
        /*
            java.lang.Object r0 = androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: FileNotFoundException -> 0x0067, all -> 0x0069
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            int r4 = r3.getDepth()     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
        L_0x0018:
            int r5 = r3.next()     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            r6 = 1
            if (r5 == r6) goto L_0x0041
            r6 = 3
            if (r5 != r6) goto L_0x0028
            int r7 = r3.getDepth()     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            if (r7 <= r4) goto L_0x0041
        L_0x0028:
            if (r5 == r6) goto L_0x0018
            r6 = 4
            if (r5 != r6) goto L_0x002e
            goto L_0x0018
        L_0x002e:
            java.lang.String r5 = r3.getName()     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
            if (r5 == 0) goto L_0x0018
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: XmlPullParserException | IOException -> 0x0049, all -> 0x0047
        L_0x0041:
            if (r2 == 0) goto L_0x0053
        L_0x0043:
            r2.close()     // Catch: IOException -> 0x0053, all -> 0x0069
            goto L_0x0053
        L_0x0047:
            r8 = move-exception
            goto L_0x0061
        L_0x0049:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r3, r4)     // Catch: all -> 0x0047
            if (r2 == 0) goto L_0x0053
            goto L_0x0043
        L_0x0053:
            boolean r2 = r1.isEmpty()     // Catch: all -> 0x0069
            if (r2 != 0) goto L_0x005a
            goto L_0x005f
        L_0x005a:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: all -> 0x0069
        L_0x005f:
            monitor-exit(r0)     // Catch: all -> 0x0069
            return r1
        L_0x0061:
            if (r2 == 0) goto L_0x0066
            r2.close()     // Catch: IOException -> 0x0066, all -> 0x0069
        L_0x0066:
            throw r8     // Catch: all -> 0x0069
        L_0x0067:
            monitor-exit(r0)     // Catch: all -> 0x0069
            return r1
        L_0x0069:
            r8 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0069
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppLocalesStorageHelper.readLocales(android.content.Context):java.lang.String");
    }
}
