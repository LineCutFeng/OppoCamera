package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AppLocalesStorageHelper {
    static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    static final String APP_LOCALES_META_DATA_HOLDER_SERVICE_NAME = "androidx.appcompat.app.AppLocalesMetadataHolderService";
    static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    static final String LOCALE_RECORD_FILE_TAG = "locales";
    static final String TAG = "AppLocalesStorageHelper";

    /* loaded from: classes.dex */
    public static class SerialExecutor implements Executor {
        Runnable mActive;
        final Executor mExecutor;
        private final Object mLock = new Object();
        final Queue<Runnable> mTasks = new ArrayDeque();

        public SerialExecutor(Executor executor) {
            this.mExecutor = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$execute$0(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                scheduleNext();
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            synchronized (this.mLock) {
                this.mTasks.add(new c(this, runnable));
                if (this.mActive == null) {
                    scheduleNext();
                }
            }
        }

        public void scheduleNext() {
            synchronized (this.mLock) {
                Runnable poll = this.mTasks.poll();
                this.mActive = poll;
                if (poll != null) {
                    this.mExecutor.execute(poll);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ThreadPerTaskExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    private AppLocalesStorageHelper() {
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "<parameter1>" is null
        	at java.base/java.util.BitSet.or(Unknown Source)
        	at jadx.core.utils.BlockUtils.lambda$getPathCross$3(BlockUtils.java:689)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:689)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.searchBottomBlock(BlockExceptionHandler.java:397)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:328)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:83)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:452)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:51)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static void persistLocales(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.NonNull java.lang.String r9) {
        /*
            java.lang.String r0 = "locales"
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : app-locales: "
            java.lang.String r3 = "Storing App Locales : Failed to persist app-locales: "
            java.lang.String r4 = ""
            boolean r4 = r9.equals(r4)
            java.lang.String r5 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            if (r4 == 0) goto L_0x0016
            r8.deleteFile(r5)
            return
        L_0x0016:
            r4 = 0
            java.io.FileOutputStream r8 = r8.openFileOutput(r5, r4)     // Catch: FileNotFoundException -> 0x0066
            org.xmlpull.v1.XmlSerializer r4 = android.util.Xml.newSerializer()
            r5 = 0
            r4.setOutput(r8, r5)     // Catch: Exception -> 0x0054, all -> 0x0052
            java.lang.String r6 = "UTF-8"
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: Exception -> 0x0054, all -> 0x0052
            r4.startDocument(r6, r7)     // Catch: Exception -> 0x0054, all -> 0x0052
            r4.startTag(r5, r0)     // Catch: Exception -> 0x0054, all -> 0x0052
            java.lang.String r6 = "application_locales"
            r4.attribute(r5, r6, r9)     // Catch: Exception -> 0x0054, all -> 0x0052
            r4.endTag(r5, r0)     // Catch: Exception -> 0x0054, all -> 0x0052
            r4.endDocument()     // Catch: Exception -> 0x0054, all -> 0x0052
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x0054, all -> 0x0052
            r0.<init>(r2)     // Catch: Exception -> 0x0054, all -> 0x0052
            r0.append(r9)     // Catch: Exception -> 0x0054, all -> 0x0052
            java.lang.String r2 = " persisted successfully."
            r0.append(r2)     // Catch: Exception -> 0x0054, all -> 0x0052
            java.lang.String r0 = r0.toString()     // Catch: Exception -> 0x0054, all -> 0x0052
            android.util.Log.d(r1, r0)     // Catch: Exception -> 0x0054, all -> 0x0052
            if (r8 == 0) goto L_0x005f
        L_0x004e:
            r8.close()     // Catch: IOException -> 0x005f
            goto L_0x005f
        L_0x0052:
            r9 = move-exception
            goto L_0x0060
        L_0x0054:
            r0 = move-exception
            java.lang.String r9 = r3.concat(r9)     // Catch: all -> 0x0052
            android.util.Log.w(r1, r9, r0)     // Catch: all -> 0x0052
            if (r8 == 0) goto L_0x005f
            goto L_0x004e
        L_0x005f:
            return
        L_0x0060:
            if (r8 == 0) goto L_0x0065
            r8.close()     // Catch: IOException -> 0x0065
        L_0x0065:
            throw r9
        L_0x0066:
            java.lang.String r8 = "Storing App Locales : FileNotFoundException: Cannot open file %s for writing "
            java.lang.Object[] r9 = new java.lang.Object[]{r5}
            java.lang.String r8 = java.lang.String.format(r8, r9)
            android.util.Log.w(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppLocalesStorageHelper.persistLocales(android.content.Context, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0039, code lost:
        r2 = r4.getAttributeValue(null, androidx.appcompat.app.AppLocalesStorageHelper.LOCALE_RECORD_ATTRIBUTE_TAG);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r3 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0042, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        if (r3 == null) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0054, code lost:
        if (r2.isEmpty() == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0056, code lost:
        android.util.Log.d(androidx.appcompat.app.AppLocalesStorageHelper.TAG, "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0060, code lost:
        r9.deleteFile(androidx.appcompat.app.AppLocalesStorageHelper.APPLICATION_LOCALES_RECORD_FILE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0063, code lost:
        return r2;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String readLocales(@androidx.annotation.NonNull android.content.Context r9) {
        /*
            java.lang.String r0 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = ""
            java.io.FileInputStream r3 = r9.openFileInput(r0)     // Catch: FileNotFoundException -> 0x006a
            org.xmlpull.v1.XmlPullParser r4 = android.util.Xml.newPullParser()     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            java.lang.String r5 = "UTF-8"
            r4.setInput(r3, r5)     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            int r5 = r4.getDepth()     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
        L_0x0017:
            int r6 = r4.next()     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            r7 = 1
            if (r6 == r7) goto L_0x0040
            r7 = 3
            if (r6 != r7) goto L_0x0027
            int r8 = r4.getDepth()     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            if (r8 <= r5) goto L_0x0040
        L_0x0027:
            if (r6 == r7) goto L_0x0017
            r7 = 4
            if (r6 != r7) goto L_0x002d
            goto L_0x0017
        L_0x002d:
            java.lang.String r6 = r4.getName()     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            java.lang.String r7 = "locales"
            boolean r6 = r6.equals(r7)     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
            if (r6 == 0) goto L_0x0017
            java.lang.String r5 = "application_locales"
            r6 = 0
            java.lang.String r2 = r4.getAttributeValue(r6, r5)     // Catch: XmlPullParserException | IOException -> 0x0048, all -> 0x0046
        L_0x0040:
            if (r3 == 0) goto L_0x0050
        L_0x0042:
            r3.close()     // Catch: IOException -> 0x0050
            goto L_0x0050
        L_0x0046:
            r9 = move-exception
            goto L_0x0064
        L_0x0048:
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r1, r4)     // Catch: all -> 0x0046
            if (r3 == 0) goto L_0x0050
            goto L_0x0042
        L_0x0050:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0060
            java.lang.String r9 = "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: "
            java.lang.String r9 = r9.concat(r2)
            android.util.Log.d(r1, r9)
            goto L_0x0063
        L_0x0060:
            r9.deleteFile(r0)
        L_0x0063:
            return r2
        L_0x0064:
            if (r3 == 0) goto L_0x0069
            r3.close()     // Catch: IOException -> 0x0069
        L_0x0069:
            throw r9
        L_0x006a:
            java.lang.String r9 = "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r1, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppLocalesStorageHelper.readLocales(android.content.Context):java.lang.String");
    }

    public static void syncLocalesToFramework(Context context) {
        ComponentName componentName = new ComponentName(context, APP_LOCALES_META_DATA_HOLDER_SERVICE_NAME);
        if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
            if (AppCompatDelegate.getApplicationLocales().isEmpty()) {
                String readLocales = readLocales(context);
                Object systemService = context.getSystemService("locale");
                if (systemService != null) {
                    AppCompatDelegate.Api33Impl.localeManagerSetApplicationLocales(systemService, AppCompatDelegate.Api24Impl.localeListForLanguageTags(readLocales));
                }
            }
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        }
    }
}
