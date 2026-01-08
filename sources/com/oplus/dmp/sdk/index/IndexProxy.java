package com.oplus.dmp.sdk.index;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.internal.AssetHelper;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import com.oplus.dmp.sdk.connector.IndexServiceProxy;
import com.oplus.dmp.sdk.index.IIndexCallback;
import com.oplus.dmp.sdk.index.IndexError;
import com.oplus.dmp.sdk.index.IndexProxy;
import com.oplus.dmp.sdk.index.config.ConfigException;
import com.oplus.dmp.sdk.index.config.FieldConfig;
import com.oplus.dmp.sdk.index.config.IndexConfig;
import com.oplus.dmp.sdk.index.utils.DataHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.wrapper.os.SystemProperties;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class IndexProxy implements IIndexProxy {
    private static final String INDEX_STATE_ERROR_MSG = "The index state is not accessible";
    private static final String PULL_DONATE_DOCMENTS = "dmp_donate_docments_pull";
    private static final int PULL_DONATE_DOCMENTS_NUM = 10;
    private static final String SAVE_DONATE_DOCMENTS = "dmp_donate_docments";
    private static final String SUFFIXES_DOCMENTS = ".txt";
    private static final String TAG = "IndexProxy";
    private static IndexServiceProxy sIndexConnector = new IndexServiceProxy();
    private Handler mHandler;
    private IndexConfig mIndexConfig;
    private IndexState mIndexState;
    private final String mResource;

    /* renamed from: com.oplus.dmp.sdk.index.IndexProxy$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$oplus$dmp$sdk$index$IndexState;

        static {
            int[] iArr = new int[IndexState.values().length];
            $SwitchMap$com$oplus$dmp$sdk$index$IndexState = iArr;
            try {
                iArr[IndexState.INDEX_STATE_INDEX_CORRUPTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$IndexState[IndexState.INDEX_STATE_CLIENT_NOT_MATCH_INDEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$IndexState[IndexState.INDEX_STATE_INDEX_STRUCTURE_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public IndexProxy(String str) {
        this.mResource = str;
    }

    private <T> IndexError.Error<Document<T>> addAndCheckValues(IndexConfig indexConfig, List<Document<T>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (FieldConfig fieldConfig : indexConfig.getFieldConfigs()) {
            if (!fieldConfig.isNullable()) {
                arrayList.add(fieldConfig.getName());
            }
            if (fieldConfig.getDefaultValue() != null) {
                arrayList2.add(fieldConfig.getName());
                arrayList3.add(fieldConfig.getDefaultValue());
            }
        }
        for (Document<T> document : list) {
            for (int i = 0; i < arrayList2.size(); i++) {
                String str = (String) arrayList2.get(i);
                if (document.getObject(str) == null) {
                    document.add(str, arrayList3.get(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                String str2 = (String) arrayList.get(i2);
                if (document.getObject(str2) == null) {
                    String a2 = if3.a("Field[", str2, "] should not be null");
                    Logger.e(TAG, a2, new Object[0]);
                    return new IndexError.Error<>(3003, a2, list);
                }
            }
        }
        return null;
    }

    private <T> IndexError<Document<T>> callService(String str, List<Document<T>> list) {
        Logger.i(TAG, lda.b("callService start, method: ", str), new Object[0]);
        final IndexError<Document<T>> indexError = new IndexError<>();
        execCall(str, list, new IIndexCallback<T>() { // from class: com.oplus.dmp.sdk.index.IndexProxy.1
            @Override // com.oplus.dmp.sdk.index.IIndexCallback
            public void onFailure(IndexError.Error<Document<T>> error) {
                indexError.addError(error);
            }

            @Override // com.oplus.dmp.sdk.index.IIndexCallback
            public void onFinish() {
            }

            @Override // com.oplus.dmp.sdk.index.IIndexCallback
            public void onSuccess(List<Document<T>> list2) {
            }
        });
        Logger.i(TAG, lda.b("callService end, method: ", str), new Object[0]);
        return indexError;
    }

    private <T> void callServiceAsync(String str, List<Document<T>> list, @NonNull IIndexCallback<T> iIndexCallback) {
        Logger.i(TAG, lda.b("callServiceAsync start, method: ", str), new Object[0]);
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new Runnable(str, list, iIndexCallback) { // from class: com.oplus.aiunit.vision.n0b
                public final /* synthetic */ String b;
                public final /* synthetic */ List c;
                public final /* synthetic */ IIndexCallback d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    IndexProxy.this.lambda$callServiceAsync$0(this.b, this.c, this.d);
                }
            });
            return;
        }
        Logger.e(TAG, "callServiceAsync failed, error: Must set looper before calling async task!", new Object[0]);
        iIndexCallback.onFailure(new IndexError.Error<>(1, "Must set looper before calling async task!", list));
        iIndexCallback.onFinish();
        Logger.i(TAG, "callServiceAsync end, method: " + str, new Object[0]);
    }

    private <T> IndexError<T> callServiceByIds(String str, List<T> list) {
        int i;
        Bundle tryOnceExecution;
        IndexProxy indexProxy = this;
        int size = list.size();
        int i2 = 0;
        Logger.i(TAG, "callServiceByIds start, method: " + str + ", total: " + size, new Object[0]);
        IndexError<T> indexError = new IndexError<>();
        int i3 = 0;
        while (true) {
            try {
                int idCountInBatch = DataHelper.getIdCountInBatch(list, i2);
                while (true) {
                    Bundle putIdentifications = DataHelper.putIdentifications(list, i2, idCountInBatch);
                    Logger.d(TAG, "callServiceByIds running, method: " + str + ", total: " + size + ", offset: " + i2 + ", count: " + idCountInBatch, new Object[i3]);
                    tryOnceExecution = indexProxy.tryOnceExecution(putIdentifications, str);
                    if (!indexProxy.isBundleOverSizeError(tryOnceExecution) || idCountInBatch <= 1) {
                        break;
                    }
                    idCountInBatch /= 2;
                }
                int i4 = i2 + idCountInBatch;
                List<T> subList = list.subList(i2, i4);
                int errorCode = indexProxy.getErrorCode(tryOnceExecution);
                if (errorCode != 0) {
                    String errorMessage = indexProxy.getErrorMessage(tryOnceExecution);
                    Logger.e(TAG, "callServiceByIds failed, method: " + str + ", offset: " + i2 + ", count: " + idCountInBatch + ", total: " + size, new Object[0]);
                    indexError.addError(errorCode, errorMessage, subList);
                }
                i = 0;
                if (i4 >= size) {
                    break;
                }
                i2 = i4;
                i3 = 0;
                indexProxy = this;
            } catch (Exception e) {
                String message = e.getMessage();
                Logger.e(TAG, k03.b("callServiceByIds failed, method: ", str, ", error: ", message), new Object[0]);
                indexError.addError(-1, message, list.subList(i2, size));
                i = 0;
            }
        }
        Logger.i(TAG, lda.b("callServiceByIds end, method: ", str), new Object[i]);
        return indexError;
    }

    private <T> void execCall(String str, List<Document<T>> list, @NonNull IIndexCallback<T> iIndexCallback) {
        Bundle tryOnceExecution;
        IndexProxy indexProxy = this;
        List<Document<T>> list2 = list;
        IndexConfig config = getConfig();
        int i = 0;
        if (config == null) {
            Logger.e(TAG, "execCall, get null config", new Object[0]);
            return;
        }
        int size = list.size();
        Logger.i(TAG, "execCall start, method: " + str + ", total: " + size, new Object[0]);
        IndexError.Error<Document<T>> addAndCheckValues = indexProxy.addAndCheckValues(config, list2);
        if (addAndCheckValues != null) {
            iIndexCallback.onFailure(addAndCheckValues);
            iIndexCallback.onFinish();
            return;
        }
        int i2 = 0;
        while (true) {
            try {
                int i3 = SystemProperties.getInt(PULL_DONATE_DOCMENTS, i);
                Logger.i(TAG, "before getDocCountInBatch " + i3, new Object[0]);
                int docCountInBatch = DataHelper.getDocCountInBatch(config, list2, i2);
                if (i3 == 1) {
                    docCountInBatch = 10;
                }
                while (true) {
                    Bundle putDocuments = DataHelper.putDocuments(config, list2, i2, docCountInBatch);
                    Logger.d(TAG, "execCall running, method: " + str + ", total: " + size + ", offset: " + i2 + ", count: " + docCountInBatch, new Object[0]);
                    tryOnceExecution = indexProxy.tryOnceExecution(putDocuments, str);
                    if (!indexProxy.isBundleOverSizeError(tryOnceExecution) || docCountInBatch <= 1) {
                        break;
                    }
                    docCountInBatch /= 2;
                    config = config;
                }
                int i4 = i2 + docCountInBatch;
                List<Document<T>> subList = list2.subList(i2, i4);
                int errorCode = indexProxy.getErrorCode(tryOnceExecution);
                if (errorCode == 0) {
                    iIndexCallback.onSuccess(subList);
                } else {
                    String errorMessage = indexProxy.getErrorMessage(tryOnceExecution);
                    Logger.e(TAG, "execCall failed, method: " + str + ", offset: " + i2 + ", count: " + docCountInBatch + ", total: " + size + ", error: " + errorMessage, new Object[0]);
                    iIndexCallback.onFailure(new IndexError.Error<>(errorCode, errorMessage, subList));
                }
                if (i4 >= size) {
                    break;
                }
                list2 = list;
                i2 = i4;
                config = config;
                i = 0;
                indexProxy = this;
            } catch (Exception e) {
                String message = e.getMessage();
                Logger.e(TAG, k03.b("execCall failed, method: ", str, ", error: ", message), new Object[0]);
                iIndexCallback.onFailure(new IndexError.Error<>(-1, message, list.subList(i2, size)));
            }
        }
        Logger.i(TAG, lda.b("execCall end, method: ", str), new Object[0]);
        iIndexCallback.onFinish();
    }

    private Uri findExistingFile(ContentResolver contentResolver, String str, String str2) {
        String[] strArr = {"_id"};
        String[] strArr2 = {str, eq.a(str2, "/")};
        MediaStore.getExternalVolumeNames(GlobalContext.getContext());
        try {
            Cursor query = contentResolver.query(MediaStore.Files.getContentUri("external"), strArr, "_display_name = ? AND relative_path = ?", strArr2, null);
            if (query != null && query.moveToFirst()) {
                Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), query.getLong(query.getColumnIndexOrThrow("_id")));
                query.close();
                return withAppendedId;
            } else if (query == null) {
                return null;
            } else {
                query.close();
                return null;
            }
        } catch (Exception e) {
            Logger.e(TAG, mz4.b(e, new StringBuilder("File query error: ")), new Object[0]);
            return null;
        }
    }

    @NonNull
    private Bundle getData(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            return Bundle.EMPTY;
        }
        return bundle2;
    }

    private Bundle getErrorBundle(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("errorCode", i);
        bundle.putString("errorMessage", str);
        return bundle;
    }

    private int getErrorCode(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt("errorCode", -1);
        }
        return -1;
    }

    private String getErrorMessage(Bundle bundle) {
        if (bundle != null) {
            return bundle.getString("errorMessage");
        }
        return null;
    }

    private Bundle getOverSizeResult(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("errorMessage", str);
        bundle.putInt("errorCode", -2);
        return bundle;
    }

    private Bundle getRequest(@NonNull String str, @NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("resource", this.mResource);
        bundle2.putString("method", str);
        bundle2.putBundle("data", bundle);
        return bundle2;
    }

    private boolean isBundleOverSizeError(@NonNull Bundle bundle) {
        if (-2 == bundle.getInt("errorCode")) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$callServiceAsync$0(String str, List list, IIndexCallback iIndexCallback) {
        execCall(str, list, iIndexCallback);
        Logger.i(TAG, lda.b("callServiceAsync end, method: ", str), new Object[0]);
    }

    @NonNull
    private Bundle tryOnceExecution(Bundle bundle, String str) {
        Logger.d(TAG, lda.b("tryOnceExecution running, method: ", str), new Object[0]);
        IndexServiceProxy.StatedBundle sendWithState = sendWithState(str, bundle);
        if (sendWithState.isSuccess()) {
            return sendWithState.getData();
        }
        if (sendWithState.isBundleOverSize()) {
            return getOverSizeResult(sendWithState.getMessage());
        }
        return getErrorBundle(2, sendWithState.getMessage());
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<Document<T>> addDocument(Document<T> document) {
        Logger.i(TAG, "addDocument start", new Object[0]);
        IndexError<Document<T>> addDocuments = addDocuments(Collections.singletonList(document));
        Logger.i(TAG, "addDocument end", new Object[0]);
        return addDocuments;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<Document<T>> addDocuments(List<Document<T>> list) {
        IndexError<Document<T>> indexError;
        Logger.i(TAG, "addDocuments start", new Object[0]);
        if (isAccessible()) {
            indexError = callService("add", list);
            if (!indexError.isSuccess()) {
                Logger.e(TAG, "addDocuments failed, error: " + indexError.errorToString(), new Object[0]);
            }
        } else {
            IndexError<Document<T>> indexError2 = new IndexError<>(1, INDEX_STATE_ERROR_MSG, list);
            Logger.e(TAG, "addDocuments failed, indexState: " + getState(), new Object[0]);
            indexError = indexError2;
        }
        Logger.i(TAG, "addDocuments end", new Object[0]);
        return indexError;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> void addDocumentsAsync(List<Document<T>> list, IIndexCallback<T> iIndexCallback) {
        Logger.i(TAG, "addDocumentsAsync start", new Object[0]);
        if (isAccessible()) {
            callServiceAsync("add", list, iIndexCallback);
            return;
        }
        Logger.e(TAG, "addDocumentsAsync failed, indexState: " + getState(), new Object[0]);
        iIndexCallback.onFailure(new IndexError.Error<>(1, INDEX_STATE_ERROR_MSG, list));
        iIndexCallback.onFinish();
        Logger.i(TAG, "addDocumentsAsync end", new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public boolean clear() {
        Logger.i(TAG, "clear start", new Object[0]);
        if (!isSuccess(send(IndexProtocol.METHOD_CLEAR))) {
            Logger.e(TAG, "clear failed", new Object[0]);
            return false;
        }
        this.mIndexConfig = null;
        this.mIndexState = null;
        Logger.i(TAG, "clear end", new Object[0]);
        return true;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<T> deleteDocument(T t) {
        Logger.i(TAG, "deleteDocument start", new Object[0]);
        IndexError<T> deleteDocuments = deleteDocuments(Collections.singletonList(t));
        Logger.i(TAG, "deleteDocument end", new Object[0]);
        return deleteDocuments;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<T> deleteDocuments(List<T> list) {
        IndexError<T> indexError;
        Logger.i(TAG, "deleteDocuments start", new Object[0]);
        if (isAccessible()) {
            indexError = callServiceByIds(IndexProtocol.METHOD_DELETE, list);
            if (!indexError.isSuccess()) {
                Logger.e(TAG, "deleteDocuments failed, error: " + indexError.errorToString(), new Object[0]);
            }
        } else {
            IndexError<T> indexError2 = new IndexError<>(1, INDEX_STATE_ERROR_MSG, list);
            Logger.e(TAG, "deleteDocuments failed, indexState: " + getState(), new Object[0]);
            indexError = indexError2;
        }
        Logger.i(TAG, "deleteDocuments end", new Object[0]);
        return indexError;
    }

    @Nullable
    public IndexConfig getConfig() {
        Logger.i(TAG, IndexProtocol.METHOD_GET_CONFIG, new Object[0]);
        if (!isAccessible()) {
            Logger.e(TAG, "getConfig failed, cannot access, indexState:" + getState(), new Object[0]);
            return null;
        }
        IndexConfig indexConfig = this.mIndexConfig;
        if (indexConfig != null) {
            return indexConfig;
        }
        Bundle send = send(IndexProtocol.METHOD_GET_CONFIG);
        if (!isSuccess(send)) {
            Logger.e(TAG, "getConfig failed: return error", new Object[0]);
            return null;
        }
        String string = getData(send).getString("data");
        if (TextUtils.isEmpty(string)) {
            Logger.w(TAG, "getConfig: no config", new Object[0]);
            return null;
        }
        try {
            this.mIndexConfig = new IndexConfig.Builder().setJsonConfig(string).build();
        } catch (ConfigException e) {
            Logger.e(TAG, "getConfig parse failed:" + Log.getStackTraceString(e), new Object[0]);
        }
        return this.mIndexConfig;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    @Nullable
    public IndexInfo getIndexInfo() {
        Logger.i(TAG, "getIndexInfo", new Object[0]);
        if (!isAccessible()) {
            Logger.e(TAG, "getIndexInfo failed, cannot access, indexState:" + getState(), new Object[0]);
            return null;
        }
        Bundle send = send(IndexProtocol.METHOD_GET_INFO);
        if (!isSuccess(send)) {
            Logger.e(TAG, "getIndexInfo failed: return error", new Object[0]);
            return null;
        }
        IndexInfo parse = IndexInfo.parse(getData(send).getString("data"));
        Logger.i(TAG, "getIndexInfo success:" + parse, new Object[0]);
        return parse;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public String getResource() {
        return this.mResource;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public IndexState getState() {
        IndexState indexState = this.mIndexState;
        if (indexState == null || IndexState.INDEX_STATE_UNKNOWN == indexState || IndexState.INDEX_STATE_INDEX_NOT_READY == indexState || IndexState.INDEX_STATE_NO_PERMISSION == indexState || IndexState.INDEX_STATE_CLIENT_NOT_MATCH_INDEX == indexState) {
            Bundle send = send(IndexProtocol.METHOD_GET_INDEX_STATE);
            if (!isSuccess(send)) {
                Logger.e(TAG, "getState failed: return error", new Object[0]);
                return IndexState.INDEX_STATE_UNKNOWN;
            }
            this.mIndexState = IndexState.parse(getData(send).getString("data"));
            Logger.i(TAG, "getState:" + this.mIndexState, new Object[0]);
        }
        return this.mIndexState;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public boolean isAccessible() {
        IndexState state = getState();
        if (IndexState.INDEX_STATE_OK == state || IndexState.INDEX_STATE_INDEX_CORRUPTED == state) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public boolean isRebuildRequired() {
        int i = AnonymousClass2.$SwitchMap$com$oplus$dmp$sdk$index$IndexState[getState().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public boolean isSuccess(Bundle bundle) {
        if (bundle == null) {
            Logger.e(TAG, "communication failed", new Object[0]);
            return false;
        }
        int errorCode = getErrorCode(bundle);
        if (errorCode == 0) {
            return true;
        }
        StringBuilder a2 = be8.a("errorCode:", errorCode, ", fail message:");
        a2.append(bundle.getString("errorMessage"));
        Logger.e(TAG, a2.toString(), new Object[0]);
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0398 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x03ed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:105:0x00a4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x00a4 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r20v0, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> java.util.List<com.oplus.dmp.sdk.index.Document<T>> loadDocments(java.lang.Class<T> r32) {
        /*
        // Method dump skipped, instructions count: 1028
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.index.IndexProxy.loadDocments(java.lang.Class):java.util.List");
    }

    public <T> void saveDocments(List<Document<T>> list) {
        Logger.d(TAG, this.mResource + "save documents: " + list.size(), new Object[0]);
        String a2 = vdo.a(new StringBuilder(), this.mResource, SUFFIXES_DOCMENTS);
        String str = Environment.DIRECTORY_DOCUMENTS;
        ContentResolver contentResolver = GlobalContext.getContext().getContentResolver();
        Uri findExistingFile = findExistingFile(contentResolver, a2, str);
        if (findExistingFile == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, a2);
            contentValues.put("mime_type", AssetHelper.DEFAULT_MIME_TYPE);
            contentValues.put("relative_path", str + "/");
            findExistingFile = contentResolver.insert(MediaStore.Files.getContentUri("external"), contentValues);
            if (findExistingFile == null) {
                Logger.e(TAG, "Failed to create file URI", new Object[0]);
                return;
            }
        }
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(findExistingFile, "wa");
            if (openOutputStream != null) {
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(openOutputStream);
                    outputStreamWriter.append((CharSequence) GsonHelper.toJson(list));
                    outputStreamWriter.append((CharSequence) "\n");
                    outputStreamWriter.flush();
                } catch (Throwable th) {
                    try {
                        openOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (openOutputStream != null) {
                openOutputStream.close();
            }
        } catch (IOException | SecurityException e) {
            Logger.e(TAG, mz4.b(e, new StringBuilder("Error writing file: ")), new Object[0]);
        }
    }

    public Bundle send(@NonNull String str) {
        return send(str, new Bundle());
    }

    public IndexServiceProxy.StatedBundle sendWithState(@NonNull String str, @NonNull Bundle bundle) {
        return sIndexConnector.callWithState(getRequest(str, bundle));
    }

    public boolean setConfig(IndexConfig indexConfig) {
        String str;
        Bundle bundle = new Bundle();
        Logger.i(TAG, "setConfig:" + indexConfig, new Object[0]);
        if (indexConfig == null) {
            Logger.w(TAG, "null config", new Object[0]);
            return false;
        }
        try {
            str = indexConfig.toJsonString();
        } catch (JSONException e) {
            Logger.e(TAG, "parse config failed:" + Log.getStackTraceString(e), new Object[0]);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.e(TAG, "empty config string", new Object[0]);
            return false;
        }
        Logger.i(TAG, lda.b("configStr:", str), new Object[0]);
        bundle.putString("data", str);
        if (isSuccess(send(IndexProtocol.METHOD_SET_CONFIG, bundle))) {
            this.mIndexConfig = indexConfig;
            return true;
        }
        Logger.e(TAG, "setConfig failed", new Object[0]);
        return false;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public void setLooper(Looper looper) {
        Logger.d(TAG, "setLooper: " + looper, new Object[0]);
        if (looper != null) {
            Handler handler = this.mHandler;
            if (handler == null || looper != handler.getLooper()) {
                this.mHandler = new Handler(looper);
                return;
            }
            return;
        }
        this.mHandler = null;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public boolean tryDailyTask() {
        Logger.i(TAG, "tryDailyTask start", new Object[0]);
        if (!isSuccess(send(IndexProtocol.METHOD_DAILY_TASK))) {
            Logger.e(TAG, "tryDailyTask failed", new Object[0]);
            return false;
        }
        Logger.i(TAG, "tryDailyTask end", new Object[0]);
        return true;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public boolean tryRearrange() {
        Logger.i(TAG, "tryRearrange start", new Object[0]);
        if (!isSuccess(send(IndexProtocol.METHOD_REARRANGE))) {
            Logger.e(TAG, "tryRearrange failed", new Object[0]);
            return false;
        }
        Logger.i(TAG, "tryRearrange end", new Object[0]);
        return true;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<Document<T>> updateDocument(Document<T> document) {
        Logger.i(TAG, "updateDocument start", new Object[0]);
        IndexError<Document<T>> updateDocuments = updateDocuments(Collections.singletonList(document));
        Logger.i(TAG, "updateDocument end", new Object[0]);
        return updateDocuments;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> IndexError<Document<T>> updateDocuments(List<Document<T>> list) {
        IndexError<Document<T>> indexError;
        Logger.i(TAG, "updateDocuments start " + this.mResource, new Object[0]);
        if (isAccessible()) {
            int i = SystemProperties.getInt(SAVE_DONATE_DOCMENTS, 0);
            Logger.i(TAG, bic.a("before start Document ", i), new Object[0]);
            if (i == 1) {
                saveDocments(list);
            }
            indexError = callService(IndexProtocol.METHOD_UPDATE, list);
            if (!indexError.isSuccess()) {
                Logger.e(TAG, "updateDocuments failed, error: " + indexError.errorToString(), new Object[0]);
            }
        } else {
            IndexError<Document<T>> indexError2 = new IndexError<>(1, INDEX_STATE_ERROR_MSG, list);
            Logger.e(TAG, "updateDocuments failed, indexState: " + getState(), new Object[0]);
            indexError = indexError2;
        }
        Logger.i(TAG, "updateDocuments end", new Object[0]);
        return indexError;
    }

    @Override // com.oplus.dmp.sdk.index.IIndexProxy
    public <T> void updateDocumentsAsync(List<Document<T>> list, IIndexCallback<T> iIndexCallback) {
        Logger.i(TAG, "updateDocumentsAsync start", new Object[0]);
        if (isAccessible()) {
            callServiceAsync(IndexProtocol.METHOD_UPDATE, list, iIndexCallback);
            return;
        }
        Logger.e(TAG, "updateDocumentsAsync failed, indexState: " + getState(), new Object[0]);
        iIndexCallback.onFailure(new IndexError.Error<>(1, INDEX_STATE_ERROR_MSG, list));
        iIndexCallback.onFinish();
        Logger.i(TAG, "updateDocumentsAsync end", new Object[0]);
    }

    public Bundle send(@NonNull String str, @NonNull Bundle bundle) {
        return sIndexConnector.call(getRequest(str, bundle));
    }
}
