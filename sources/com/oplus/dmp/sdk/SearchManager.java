package com.oplus.dmp.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.oplus.aiunit.vision.bkj;
import com.oplus.aiunit.vision.ffc;
import com.oplus.aiunit.vision.qfc;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xdo;
import com.oplus.dmp.sdk.analyzer.DictFileProvider;
import com.oplus.dmp.sdk.analyzer.IAnalyzer;
import com.oplus.dmp.sdk.analyzer.local.LocalAnalyzer;
import com.oplus.dmp.sdk.analyzer.local.dict.manager.DictManager;
import com.oplus.dmp.sdk.appsearch.DmpDatabase;
import com.oplus.dmp.sdk.appsearch.DmpDatabaseManager;
import com.oplus.dmp.sdk.appsearch.DmpSchema;
import com.oplus.dmp.sdk.client.AnalyzerFactory;
import com.oplus.dmp.sdk.client.SearchClient;
import com.oplus.dmp.sdk.client.SearchClientFactory;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import com.oplus.dmp.sdk.common.dict.DmpSdkDictManager;
import com.oplus.dmp.sdk.common.exception.ParseException;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.thread.ThreadUtils;
import com.oplus.dmp.sdk.common.utils.ExceptionUtil;
import com.oplus.dmp.sdk.connector.MainServiceProxy;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;

@Keep
/* loaded from: classes5.dex */
public class SearchManager {
    private static final int INITIALIZE_WAITING_TIME_OUT = 3000;
    private static final SearchManager INSTANCE = new SearchManager();
    private static final Pattern RESOURCE_PATTERN = Pattern.compile("^(.*?)#(.*?)_(.*?)(-.*)?$");
    private static final int STATUS_DOING = 1;
    private static final int STATUS_DONE = 2;
    private static final int STATUS_IDLE = 0;
    private static final int STATUS_TIMEOUT = 3;
    private static final String TAG = "SearchManager";
    private static final String TEST_TEXT = "这是一个测试字符串";
    private static final int WAITING_TIME_OUT = 3000;
    private volatile IAnalyzer mAnalyzer;
    private volatile DmpSdkDictManager mDmpSdkDictManager;
    private int[] mSupportVersions;
    private int mApiVersion = -1;
    private boolean mLocalQueryParserInitSuccess = false;
    private boolean mTryAnalyzeSuccess = false;
    private final HashMap<String, SearchClient> mSearchClients = new HashMap<>();
    private final AnalyzerFactory mAnalyzerFactory = new AnalyzerFactory();
    private final SearchClientFactory mClientFactory = new SearchClientFactory();
    private final MainServiceProxy mService = new MainServiceProxy();
    private final AtomicInteger mCheckFlag = new AtomicInteger(0);

    private SearchManager() {
    }

    private void checkAnalyzer() {
        boolean z;
        IAnalyzer analyzer = getAnalyzer();
        if (analyzer == null) {
            this.mTryAnalyzeSuccess = false;
            return;
        }
        try {
            if (analyzer.analyze(TEST_TEXT) != null) {
                z = true;
            } else {
                z = false;
            }
            this.mTryAnalyzeSuccess = z;
        } catch (ParseException | NullPointerException e) {
            Log.e(TAG, "Analyzer threw exception", e);
            this.mTryAnalyzeSuccess = false;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: checkServiceStateAsync */
    public void lambda$init$0(InitConfig initConfig, IInitCallback iInitCallback) {
        boolean z = false;
        if (this.mCheckFlag.get() == 2) {
            Logger.i(TAG, "check done", new Object[0]);
            return;
        }
        synchronized (this.mCheckFlag) {
            this.mCheckFlag.compareAndSet(0, 1);
            boolean init = LocalAnalyzer.init(initConfig.getLocalAnalyzerConfigure());
            this.mLocalQueryParserInitSuccess = init;
            if (iInitCallback != null) {
                iInitCallback.onLocalAnalyzerInitEnd(init);
            }
            this.mApiVersion = this.mService.checkApiVersion(this.mSupportVersions);
            Logger.i(TAG, "init client for versions%s and matched:%d", Arrays.toString(this.mSupportVersions), Integer.valueOf(this.mApiVersion));
            this.mCheckFlag.compareAndSet(1, 2);
            this.mCheckFlag.notifyAll();
        }
        checkAnalyzer();
        if (iInitCallback != null) {
            if (isRemoteServiceAvailable() && this.mTryAnalyzeSuccess) {
                z = true;
            }
            iInitCallback.onRemoteServiceInitEnd(z);
        }
    }

    private boolean checkWaitService() {
        if (this.mCheckFlag.get() <= 1) {
            synchronized (this.mCheckFlag) {
                if (this.mCheckFlag.get() < 2) {
                    try {
                        this.mCheckFlag.wait(3000);
                    } catch (InterruptedException unused) {
                        Log.w(TAG, "waiting initialize interrupted!");
                    }
                }
                if (this.mCheckFlag.get() == 0) {
                    Log.e(TAG, "Check still not be started, please init first.");
                    throw new IllegalStateException("Check still not be started");
                } else if (this.mCheckFlag.get() == 2) {
                    return true;
                } else {
                    Log.e(TAG, "service check is still not finish, please check.");
                    this.mCheckFlag.compareAndSet(1, 3);
                    return false;
                }
            }
        } else if (this.mCheckFlag.get() == 2) {
            return true;
        } else {
            return false;
        }
    }

    private void cleanDictProviderFolder() {
        synchronized (DmpSdkDictManager.UPDATE_DICT_LOCK) {
            new File(GlobalContext.getContext().getFilesDir().getAbsolutePath() + File.separator + DmpSdkDictManager.DICT_PROVIDER_PATH);
            Logger.d(TAG, "SearchManager cleanDictProviderFolder don't delete file", new Object[0]);
        }
    }

    private void getDmpDatabases(List<String> list) {
        if (list == null) {
            Logger.i(TAG, "getDmpDatabases: externalResources is null", new Object[0]);
            return;
        }
        DmpDatabaseManager.getInstance().clear();
        for (String str : list) {
            Matcher matcher = RESOURCE_PATTERN.matcher(str);
            if (matcher.find()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                String group3 = matcher.group(3);
                String str2 = TAG;
                Logger.i(str2, vdo.a(xdo.a("getDmpDatabases: packageName = [", group, "],databaseName = [", group2, "],schemaName = ["), group3, "]"), new Object[0]);
                if (!TextUtils.isEmpty(group) && !TextUtils.isEmpty(group2) && !TextUtils.isEmpty(group3)) {
                    DmpDatabase database = DmpDatabaseManager.getInstance().getDatabase(group, group2);
                    if (database == null) {
                        Logger.i(str2, "getDmpDatabases: create dmpDatabase & dmpSchema", new Object[0]);
                        DmpDatabase dmpDatabase = new DmpDatabase(group, group2);
                        dmpDatabase.addSchema(new DmpSchema(group2, group3));
                        DmpDatabaseManager.getInstance().updateDatabase(dmpDatabase);
                    } else {
                        Logger.i(str2, "getDmpDatabases: add DmpSchema", new Object[0]);
                        database.addSchema(new DmpSchema(group2, group3));
                    }
                }
            }
        }
    }

    private List<String> getFailedUpdateRemoteDict(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<String> stringArrayList = bundle.getStringArrayList(BusinessConstants.FAILED_UPDATE_DICTS_KEY);
        if (stringArrayList != null) {
            arrayList.addAll(stringArrayList);
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(BusinessConstants.FAILED_COPY_DICTS_KEY);
        if (stringArrayList2 != null) {
            arrayList.addAll(stringArrayList2);
        }
        return arrayList;
    }

    public static SearchManager getInstance() {
        return INSTANCE;
    }

    private void moveDictFileToProviderPath(DictConfig dictConfig) {
        String dictFileFolderPath = dictConfig.getDictFileFolderPath();
        String str = File.separator;
        if (dictFileFolderPath.endsWith(str)) {
            dictFileFolderPath = dictFileFolderPath.substring(0, dictFileFolderPath.length() - str.length());
            dictConfig.setDictFileFolderPath(dictFileFolderPath);
        }
        String str2 = GlobalContext.getContext().getFilesDir().getAbsolutePath() + str + DmpSdkDictManager.DICT_PROVIDER_PATH;
        if (!str2.equals(dictFileFolderPath)) {
            synchronized (DmpSdkDictManager.UPDATE_DICT_LOCK) {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                Files.copy(Paths.get(dictConfig.getDictFileFolderPath(), dictConfig.getDictFileName()), Paths.get(str2, dictConfig.getDictFileName()), StandardCopyOption.REPLACE_EXISTING);
            }
            dictConfig.setDictFileFolderPath(str2);
        }
    }

    private HashMap<String, DictConfig> putDictsToProviderPath(List<String> list, List<HashSet<String>> list2) {
        StringBuilder sb = new StringBuilder();
        sb.append(GlobalContext.getContext().getFilesDir().getAbsolutePath());
        String a2 = vdo.a(sb, File.separator, DmpSdkDictManager.DICT_PROVIDER_PATH);
        File file = new File(a2);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        int size = list.size();
        HashMap<String, DictConfig> hashMap = new HashMap<>();
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            List list3 = (List) list2.get(i).stream().sorted().collect(Collectors.toList());
            synchronized (DmpSdkDictManager.UPDATE_DICT_LOCK) {
                String str2 = str + DictFileProvider.RAM_DICT_SUFFIX;
                File file2 = new File(a2 + File.separator + str2);
                try {
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileUtils.writeLines(file2, list3);
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        try {
                            hashMap.put(str, new DictConfig.Builder().setDictName(str).setDictType(DictConfig.DictType.PLAINTEXT_HASH_SET).setElemType(DictConfig.ElemType.STRING).setMd5(new String(Hex.encodeHex(DigestUtils.md5(fileInputStream)))).setDictFileName(str2).setDictFileFolderPath(a2).build());
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                            break;
                        }
                    } catch (IOException e) {
                        Logger.w(TAG, "calculate md5 for dict file failed, message = " + e.getMessage(), new Object[0]);
                    }
                } catch (IOException e2) {
                    Logger.w(TAG, "write dict to provider dict folder path failed! message = " + e2.getMessage(), new Object[0]);
                }
            }
        }
        return hashMap;
    }

    public void destroy() {
        synchronized (this.mCheckFlag) {
            this.mCheckFlag.set(0);
            this.mSearchClients.clear();
            this.mLocalQueryParserInitSuccess = false;
            this.mTryAnalyzeSuccess = false;
            this.mSupportVersions = null;
            this.mDmpSdkDictManager = null;
        }
    }

    public IAnalyzer getAnalyzer() {
        if (this.mAnalyzer == null && checkWaitService()) {
            synchronized (IAnalyzer.class) {
                if (this.mAnalyzer == null) {
                    Logger.i(TAG, "getAnalyzer create", new Object[0]);
                    this.mAnalyzer = this.mAnalyzerFactory.create(this.mApiVersion);
                }
            }
        }
        return this.mAnalyzer;
    }

    @Nullable
    public SearchClient getClient(String str) {
        return getClient(str, GlobalContext.getPackageName());
    }

    public DmpSdkDictManager getDmpDictManager() {
        if (this.mDmpSdkDictManager == null && checkWaitService()) {
            synchronized (DmpSdkDictManager.class) {
                if (this.mDmpSdkDictManager == null) {
                    Logger.i(TAG, "start create DmpDictManager", new Object[0]);
                    this.mDmpSdkDictManager = new DmpSdkDictManager(this.mService, this.mApiVersion);
                }
            }
        }
        return this.mDmpSdkDictManager;
    }

    public IAnalyzer getLocalAnalyzer() {
        if (DictManager.getInstance().checkInit()) {
            return new LocalAnalyzer();
        }
        return null;
    }

    public void init(Context context, InitConfig initConfig) {
        init(context, initConfig, null);
    }

    public boolean initSync(Context context, InitConfig initConfig) {
        init(context, initConfig);
        return checkWaitService();
    }

    public boolean isAnalyzerAvailable() {
        checkWaitService();
        return this.mLocalQueryParserInitSuccess;
    }

    public boolean isRemoteServiceAvailable() {
        if (!checkWaitService() || this.mApiVersion <= -1) {
            return false;
        }
        return true;
    }

    public boolean isServiceAvailable() {
        if (!checkWaitService() || !this.mLocalQueryParserInitSuccess || this.mApiVersion <= -1) {
            return false;
        }
        return true;
    }

    public void queryDmpExternalResources(String str) {
        MainServiceProxy mainServiceProxy = this.mService;
        if (mainServiceProxy == null || this.mApiVersion == -1) {
            Logger.i(TAG, "queryDmpExternalResources: service is null or apiVersion is invalid", new Object[0]);
            return;
        }
        Bundle queryDmpExternalResources = mainServiceProxy.queryDmpExternalResources(str);
        if (queryDmpExternalResources == null) {
            Logger.i(TAG, "queryDmpExternalResources: result is null", new Object[0]);
        } else {
            getDmpDatabases(queryDmpExternalResources.getStringArrayList(BusinessConstants.EXTERNAL_RESOURCES_KEY));
        }
    }

    @Deprecated
    public synchronized Pair<List<String>, List<String>> updateDict(List<DictConfig> list) {
        List<String> updateRemoteDict;
        ArrayList arrayList;
        updateRemoteDict = updateRemoteDict(list);
        arrayList = new ArrayList();
        DictManager.getInstance().setUpdateNerDict(list);
        if (DictManager.getInstance().checkInit()) {
            DictManager.getInstance().dealWithNonTimeNerDict(arrayList);
        }
        return new Pair<>(updateRemoteDict, arrayList);
    }

    @Deprecated
    public List<String> updateRemoteDict(List<DictConfig> list) {
        if (this.mService == null || this.mApiVersion == -1) {
            return (List) list.stream().map(new qfc(2)).collect(Collectors.toList());
        }
        ArrayList<Uri> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        synchronized (DmpSdkDictManager.UPDATE_DICT_LOCK) {
            for (DictConfig dictConfig : list) {
                moveDictFileToProviderPath(dictConfig);
                File file = new File(dictConfig.getDictFileFolderPath() + File.separator + dictConfig.getDictFileName());
                if (!file.exists() || !file.isFile()) {
                    String str = TAG;
                    Logger.i(str, "updateDict wrong: not exist dictionary or provide wrong file,name = [" + dictConfig.getDictName() + "]", new Object[0]);
                    arrayList3.add(dictConfig.getDictName());
                } else {
                    Context context = GlobalContext.getContext();
                    Uri uriForFile = FileProvider.getUriForFile(context, GlobalContext.getPackageConst(BusinessConstants.PROVIDER_SUFFIX_DICT_FILE), file);
                    context.grantUriPermission("com.oplus.dmp", uriForFile, 3);
                    arrayList.add(uriForFile);
                    arrayList2.add(dictConfig);
                }
            }
            Bundle updateAnalyzerDictionary = this.mService.updateAnalyzerDictionary(arrayList2, arrayList, true, false);
            Iterator<Uri> it = arrayList.iterator();
            while (it.hasNext()) {
                GlobalContext.getContext().revokeUriPermission("com.oplus.dmp", it.next(), 3);
            }
            List<String> failedUpdateRemoteDict = getFailedUpdateRemoteDict(updateAnalyzerDictionary);
            if (failedUpdateRemoteDict == null) {
                return (List) list.stream().map(new ffc(3)).collect(Collectors.toList());
            }
            arrayList3.addAll(failedUpdateRemoteDict);
            return arrayList3;
        }
    }

    @Nullable
    public SearchClient getClient(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            Logger.i(TAG, "getClient failed: invalid resource name", new Object[0]);
            return null;
        } else if (!checkWaitService()) {
            Logger.i(TAG, "getClient failed: service not support", new Object[0]);
            return null;
        } else {
            SearchClient searchClient = this.mSearchClients.get(str);
            if (searchClient == null) {
                Logger.d(TAG, "create client for %s, and version: %d", str, Integer.valueOf(this.mApiVersion));
                searchClient = this.mClientFactory.create(str2, str, this.mApiVersion);
                if (searchClient != null) {
                    this.mSearchClients.put(str, searchClient);
                }
            }
            return searchClient;
        }
    }

    public void init(Context context, InitConfig initConfig, IInitCallback iInitCallback) {
        GlobalContext.setContext(context);
        if (initConfig.getLogger() != null) {
            Logger.init(initConfig.getLogger());
        } else {
            Logger.init(false);
        }
        synchronized (this.mCheckFlag) {
            this.mSupportVersions = initConfig.getSupportVersions();
        }
        ThreadUtils.execute(new bkj(0, this, initConfig, iInitCallback));
    }

    @Deprecated
    public synchronized Pair<List<String>, List<String>> updateDict(List<String> list, List<HashSet<String>> list2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ExceptionUtil.assertEqual(list, list2, "dictNames and dictContents length is not equal");
        arrayList = new ArrayList();
        HashMap<String, DictConfig> putDictsToProviderPath = putDictsToProviderPath(list, list2);
        for (String str : list) {
            if (!putDictsToProviderPath.containsKey(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(updateRemoteDict(new ArrayList(putDictsToProviderPath.values())));
        cleanDictProviderFolder();
        HashMap<String, List<String>> hashMap = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            String str2 = list.get(i);
            Iterator<String> it = list2.get(i).iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!hashMap.containsKey(next)) {
                    hashMap.put(next, new ArrayList());
                }
                hashMap.get(next).add(str2);
            }
        }
        arrayList2 = new ArrayList();
        DictManager.getInstance().setNerDynamicDict(hashMap);
        if (DictManager.getInstance().checkInit()) {
            DictManager.getInstance().dealWithNonTimeNerDict(arrayList2);
        }
        return new Pair<>(arrayList, arrayList2);
    }
}
