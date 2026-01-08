package com.oplus.dmp.sdk.common.dict;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.FileProvider;
import com.oplus.aiunit.vision.adc;
import com.oplus.aiunit.vision.bdc;
import com.oplus.aiunit.vision.fu0;
import com.oplus.aiunit.vision.gu0;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.analyzer.DictFileProvider;
import com.oplus.dmp.sdk.analyzer.local.dict.manager.DictManager;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.ExceptionUtil;
import com.oplus.dmp.sdk.connector.MainServiceProxy;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;

/* loaded from: classes5.dex */
public class DmpSdkDictManager {
    public static final String DICT_PROVIDER_PATH;
    private static final String TAG;
    public static final Object UPDATE_DICT_LOCK = new Object();
    private int mApiVersion;
    private final MainServiceProxy mService;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DmpSdkDictManager(MainServiceProxy mainServiceProxy, int i) {
        this.mService = mainServiceProxy;
        this.mApiVersion = i;
    }

    private void cleanDictProviderFolder() {
        synchronized (UPDATE_DICT_LOCK) {
            new File(GlobalContext.getContext().getFilesDir().getAbsolutePath() + File.separator + DICT_PROVIDER_PATH);
            Logger.d(TAG, "DmpSdkDictManager cleanDictProviderFolder don't delete file", new Object[0]);
        }
    }

    @Nullable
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

    public static /* synthetic */ HashSet lambda$putDictsToProviderPath$0(String str) {
        return new HashSet();
    }

    public static /* synthetic */ boolean lambda$putDictsToProviderPath$1(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }
        return true;
    }

    private void moveDictFileToProviderPath(DictConfig dictConfig) {
        String dictFileFolderPath = dictConfig.getDictFileFolderPath();
        String str = File.separator;
        if (dictFileFolderPath.endsWith(str)) {
            dictFileFolderPath = dictFileFolderPath.substring(0, dictFileFolderPath.length() - str.length());
            dictConfig.setDictFileFolderPath(dictFileFolderPath);
        }
        String str2 = GlobalContext.getContext().getFilesDir().getAbsolutePath() + str + DICT_PROVIDER_PATH;
        if (!str2.equals(dictFileFolderPath)) {
            synchronized (UPDATE_DICT_LOCK) {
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
        FileInputStream fileInputStream;
        if (list == null || list2 == null || list.size() != list2.size()) {
            Logger.e(TAG, "dictName or dictContents has error", new Object[0]);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(GlobalContext.getContext().getFilesDir().getAbsolutePath());
        String a2 = vdo.a(sb, File.separator, DICT_PROVIDER_PATH);
        File file = new File(a2);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        int size = list.size();
        HashMap<String, DictConfig> hashMap = new HashMap<>();
        HashMap hashMap2 = new HashMap();
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            HashSet<String> hashSet = list2.get(i);
            if (!(str == null || hashSet == null)) {
                ((HashSet) hashMap2.computeIfAbsent(str, new fu0(1))).addAll((Collection) hashSet.stream().filter(new gu0(2)).collect(Collectors.toSet()));
            }
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            String str2 = (String) entry.getKey();
            List list3 = (List) ((HashSet) entry.getValue()).stream().sorted().collect(Collectors.toList());
            synchronized (UPDATE_DICT_LOCK) {
                String str3 = str2 + DictFileProvider.RAM_DICT_SUFFIX;
                File file2 = new File(a2 + File.separator + str3);
                try {
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileUtils.writeLines(file2, list3);
                    try {
                        fileInputStream = new FileInputStream(file2);
                    } catch (IOException e) {
                        Logger.w(TAG, "calculate md5 for dict file failed, message = " + e.getMessage(), new Object[0]);
                    }
                    try {
                        hashMap.put(str2, new DictConfig.Builder().setDictName(str2).setDictType(DictConfig.DictType.PLAINTEXT_HASH_SET).setElemType(DictConfig.ElemType.STRING).setMd5(new String(Hex.encodeHex(DigestUtils.md5(fileInputStream)))).setDictFileName(str3).setDictFileFolderPath(a2).build());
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
                } catch (IOException e2) {
                    Logger.w(TAG, "write dict to provider dict folder path failed! message = " + e2.getMessage(), new Object[0]);
                }
            }
        }
        return hashMap;
    }

    public void cleanRemoteDict(List<String> list) {
        cleanRemoteDict(list, true);
    }

    public Pair<List<String>, List<String>> updateDict(List<String> list, List<HashSet<String>> list2) {
        return updateDict(list, list2, true);
    }

    public Pair<List<String>, List<String>> updateDictWithStemming(List<String> list, List<HashSet<String>> list2) {
        return updateDict(list, list2, true, true);
    }

    public synchronized List<String> updateLocalDict(List<DictConfig> list) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        DictManager.getInstance().setUpdateNerDict(list);
        if (DictManager.getInstance().checkInit()) {
            DictManager.getInstance().dealWithNonTimeNerDict(arrayList);
        }
        return arrayList;
    }

    public List<String> updateRemoteDict(List<DictConfig> list) {
        return updateRemoteDict(list, true, false);
    }

    public void cleanRemoteDict(List<String> list, boolean z) {
        MainServiceProxy mainServiceProxy = this.mService;
        if (mainServiceProxy == null || this.mApiVersion <= -1) {
            throw new IllegalStateException("can not update dmp dict while remote service not available");
        }
        mainServiceProxy.clearDmpDict(list, z);
    }

    public Pair<List<String>, List<String>> updateDict(List<DictConfig> list) {
        return updateDict(list, true);
    }

    public Pair<List<String>, List<String>> updateDictWithStemming(List<DictConfig> list) {
        return updateDict(list, true, true);
    }

    public synchronized List<String> updateRemoteDict(List<DictConfig> list, boolean z, boolean z2) {
        if (!(this.mService == null || this.mApiVersion == -1)) {
            ArrayList<Uri> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            synchronized (UPDATE_DICT_LOCK) {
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
                Bundle updateAnalyzerDictionary = this.mService.updateAnalyzerDictionary(arrayList2, arrayList, z, z2);
                Iterator<Uri> it = arrayList.iterator();
                while (it.hasNext()) {
                    GlobalContext.getContext().revokeUriPermission("com.oplus.dmp", it.next(), 3);
                }
                List<String> failedUpdateRemoteDict = getFailedUpdateRemoteDict(updateAnalyzerDictionary);
                if (failedUpdateRemoteDict == null) {
                    return (List) list.stream().map(new adc(2)).collect(Collectors.toList());
                }
                arrayList3.addAll(failedUpdateRemoteDict);
                return arrayList3;
            }
        }
        return (List) list.stream().map(new bdc(1)).collect(Collectors.toList());
    }

    public synchronized Pair<List<String>, List<String>> updateDict(List<DictConfig> list, boolean z) {
        return updateDict(list, z, false);
    }

    public synchronized Pair<List<String>, List<String>> updateDict(List<DictConfig> list, boolean z, boolean z2) {
        List<String> updateRemoteDict;
        ArrayList arrayList;
        updateRemoteDict = updateRemoteDict(list, z, z2);
        arrayList = new ArrayList();
        DictManager.getInstance().setUpdateNerDict(list);
        if (DictManager.getInstance().checkInit()) {
            DictManager.getInstance().dealWithNonTimeNerDict(arrayList);
        }
        return new Pair<>(updateRemoteDict, arrayList);
    }

    public synchronized Pair<List<String>, List<String>> updateDict(List<String> list, List<HashSet<String>> list2, boolean z) {
        return updateDict(list, list2, z, false);
    }

    public synchronized Pair<List<String>, List<String>> updateDict(List<String> list, List<HashSet<String>> list2, boolean z, boolean z2) {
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
        arrayList.addAll(updateRemoteDict(new ArrayList(putDictsToProviderPath.values()), z, z2));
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
