package com.oplus.aiunit.core;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.system.ErrnoException;
import com.oplus.aiunit.core.base.SdkParamCompat;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.FrameTag;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.l68;
import com.oplus.aiunit.vision.yxh;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Charsets;

/* loaded from: classes6.dex */
public class FramePackage implements Parcelable {
    public static final String JSON_RESULT_NAME = "package::json_result";
    public static final String JSON_SOURCE_NAME = "package::json_source";
    private static final String TAG = "FramePackage";
    private final Map<String, ShareMemoryHolder> mBigDataMap;
    private final List<FrameUnit> mFrameUnitList;
    private final ParamPackage mParamPackage;
    private static final Long DATA_SIZE_THRESHOLD = 512000L;
    public static final Parcelable.Creator<FramePackage> CREATOR = new Parcelable.Creator<FramePackage>() { // from class: com.oplus.aiunit.core.FramePackage.1
        @Override // android.os.Parcelable.Creator
        public FramePackage createFromParcel(Parcel parcel) {
            return new FramePackage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FramePackage[] newArray(int i) {
            return new FramePackage[i];
        }
    };

    public FramePackage() {
        this.mFrameUnitList = new ArrayList();
        this.mParamPackage = new ParamPackage();
        this.mBigDataMap = new HashMap();
    }

    private boolean isKeyInputOrOutput(String str) {
        if (str.equals("package::json_source") || str.equals("package::json_result")) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearAllBigDataShareMemory$0(String str, ShareMemoryHolder shareMemoryHolder) {
        if (shareMemoryHolder != null) {
            shareMemoryHolder.close();
        }
    }

    private String readOutputFromShareMemory(String str) {
        ShareMemoryHolder shareMemoryHolder = this.mBigDataMap.get(str);
        if (shareMemoryHolder == null) {
            return null;
        }
        if (isKeyInputOrOutput(str)) {
            try {
                SharedMemory sharedMemory = shareMemoryHolder.getSharedMemory();
                if (sharedMemory == null) {
                    AILog.w(TAG, "share memory is null but big data share memory is not null");
                    return null;
                }
                ByteBuffer mapReadOnly = sharedMemory.mapReadOnly();
                int limit = mapReadOnly.limit() - mapReadOnly.position();
                byte[] bArr = new byte[limit];
                mapReadOnly.get(bArr);
                AILog.d(TAG, "read " + str + " from share memory with " + limit);
                String str2 = new String(bArr, Charsets.UTF_8);
                this.mParamPackage.setParamStringNoPrint(str, str2);
                SharedMemory.unmap(mapReadOnly);
                return str2;
            } catch (ErrnoException | IllegalArgumentException e) {
                AILog.e(TAG, "readOutputFromShareMemory", e);
            }
        } else {
            AILog.d(TAG, "" + str + ", " + shareMemoryHolder);
        }
        return null;
    }

    public boolean addShareMemory(String str, byte[] bArr) {
        SharedMemory sharedMemory;
        AILog.i(TAG, "addShareMemory: " + str);
        if (!(bArr == null || bArr.length == 0)) {
            ShareMemoryHolder shareMemoryHolder = this.mBigDataMap.get(str);
            if (shareMemoryHolder != null) {
                shareMemoryHolder.close();
            }
            ShareMemoryHolder createBigDataShareMemory = ShareMemoryHolder.createBigDataShareMemory(bArr.length);
            if (createBigDataShareMemory == null || (sharedMemory = createBigDataShareMemory.getSharedMemory()) == null) {
                return false;
            }
            try {
                ByteBuffer mapReadWrite = sharedMemory.mapReadWrite();
                mapReadWrite.put(bArr);
                SharedMemory.unmap(mapReadWrite);
                this.mBigDataMap.put(str, createBigDataShareMemory);
                AILog.i(TAG, "addShareMemory: " + str + " success");
                return true;
            } catch (ErrnoException | IllegalArgumentException e) {
                it1.b(e, yxh.a("addShareMemory: ", str, " failed. "), TAG);
            }
        }
        return false;
    }

    public boolean attachConfigPackage(ConfigPackage configPackage) {
        boolean z = false;
        if (configPackage == null) {
            AILog.e(TAG, "invalid config package can't find.");
            return false;
        } else if (this.mFrameUnitList.isEmpty()) {
            return true;
        } else {
            for (FrameUnit frameUnit : this.mFrameUnitList) {
                if (equalConfigPackage(configPackage, "package::config_uuid")) {
                    SharedMemory shareMemoryHolder = configPackage.getShareMemoryHolder(frameUnit.getUUID());
                    if (shareMemoryHolder != null) {
                        frameUnit.setSharedMemory(shareMemoryHolder);
                        z = true;
                    }
                } else {
                    AILog.e(TAG, "invalid uuid from while attach, means start != process");
                }
            }
            return z;
        }
    }

    public void clearAllBigDataShareMemory() {
        this.mBigDataMap.forEach(new l68());
        this.mBigDataMap.clear();
    }

    public void clearBigDataShareMemory(String str) {
        ShareMemoryHolder shareMemoryHolder = this.mBigDataMap.get(str);
        if (shareMemoryHolder != null) {
            shareMemoryHolder.close();
            this.mBigDataMap.remove(str);
        }
    }

    public void clearJsonMemory() {
        String[] strArr = {"package::json_source", "package::json_result"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            ShareMemoryHolder shareMemoryHolder = this.mBigDataMap.get(str);
            if (shareMemoryHolder != null) {
                shareMemoryHolder.close();
                this.mBigDataMap.remove(str);
            }
        }
    }

    public void deepCopy(FramePackage framePackage) {
        this.mFrameUnitList.clear();
        this.mFrameUnitList.addAll(framePackage.getFrameUnitList());
        this.mParamPackage.cleanParam();
        this.mParamPackage.mergeParam(framePackage.getParamPackage());
        this.mBigDataMap.clear();
        this.mBigDataMap.putAll(framePackage.getBigDataMap());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equalConfigPackage(ConfigPackage configPackage, String str) {
        return configPackage.getParamPackage().getParam(str).equals(this.mParamPackage.getParam(str));
    }

    public void fromConfigPackage(ConfigPackage configPackage, String str) {
        this.mParamPackage.setParam(str, configPackage.getParamPackage().getParam(str));
    }

    public Map<String, ShareMemoryHolder> getBigDataMap() {
        return this.mBigDataMap;
    }

    public ErrorCode getErrorCode() {
        String paramStr = this.mParamPackage.getParamStr(ParamsKt.PARAM_KEY_ERROR_CODE);
        if (paramStr == null || paramStr.isEmpty()) {
            return ErrorCode.kErrorNone;
        }
        return ErrorCode.find(Integer.parseInt(paramStr));
    }

    public String getErrorMessage() {
        return this.mParamPackage.getParamStr(ParamsKt.PARAM_KEY_ERROR_MESSAGE);
    }

    public FrameUnit getFrameUnit(int i) {
        if (this.mFrameUnitList.size() <= i) {
            return null;
        }
        return this.mFrameUnitList.get(i);
    }

    public FrameUnit getFrameUnitByTag(String str, String str2) {
        for (Map.Entry<Integer, FrameTag> entry : FrameTag.getTagsByType(getParamStr("package::frame_tag_group"), str2).entrySet()) {
            FrameTag value = entry.getValue();
            if (value != null && value.tag.equals(str)) {
                return getFrameUnit(value.packageOrder.intValue());
            }
        }
        return null;
    }

    public List<FrameUnit> getFrameUnitList() {
        return this.mFrameUnitList;
    }

    public int getIntErrorCode() {
        String paramStr = this.mParamPackage.getParamStr(ParamsKt.PARAM_KEY_ERROR_CODE);
        if (paramStr == null || paramStr.isEmpty()) {
            return ErrorCode.kErrorNone.value();
        }
        try {
            return Integer.parseInt(paramStr);
        } catch (NumberFormatException unused) {
            AILog.e(TAG, "invalid error code");
            return ErrorCode.kErrorInvalidParam.value();
        }
    }

    public float getParamFloat(String str) {
        return this.mParamPackage.getParamFloat(str);
    }

    public int getParamInt(String str) {
        return this.mParamPackage.getParamInt(str);
    }

    public ParamPackage getParamPackage() {
        return this.mParamPackage;
    }

    public String getParamStr(String str) {
        return this.mParamPackage.getParamStr(str);
    }

    public void mergeParam(ParamPackage paramPackage) {
        this.mParamPackage.mergeParam(paramPackage);
    }

    public boolean moveBigDataToShareMemory(String str) {
        ShareMemoryHolder moveBigDataToShareMemory = moveBigDataToShareMemory(str, this.mBigDataMap.get(str));
        this.mBigDataMap.put(str, moveBigDataToShareMemory);
        return moveBigDataToShareMemory != null;
    }

    public boolean moveInOutBigDataToShareMemory() {
        boolean moveBigDataToShareMemory = moveBigDataToShareMemory("package::json_source");
        if (moveBigDataToShareMemory("package::json_result") || moveBigDataToShareMemory) {
            return true;
        }
        return false;
    }

    public void readFromParcel(Parcel parcel) {
        parcel.readTypedList(this.mFrameUnitList, FrameUnit.CREATOR);
        parcel.readMap(this.mParamPackage.getParamMap(), null);
        SdkParamCompat.compat(this.mParamPackage.getParamMap());
        parcel.readMap(this.mBigDataMap, getClass().getClassLoader());
        try {
            this.mParamPackage.setParamExtra(parcel.readBundle(getClass().getClassLoader()));
        } catch (IllegalStateException e) {
            AILog.e(TAG, "readFromParcel: " + e);
        }
    }

    public boolean readInOutBigDataFromShareMemory() {
        boolean z;
        if (readOutputFromShareMemory("package::json_source") == null) {
            z = false;
        } else {
            z = true;
        }
        if (readOutputFromShareMemory("package::json_result") != null || z) {
            return true;
        }
        return false;
    }

    public byte[] removeShareMemory(String str) {
        AILog.i(TAG, "removeShareMemory: " + str);
        ShareMemoryHolder shareMemoryHolder = this.mBigDataMap.get(str);
        if (shareMemoryHolder == null) {
            AILog.w(TAG, "removeShareMemory: not found for " + str);
            return null;
        }
        try {
            SharedMemory sharedMemory = shareMemoryHolder.getSharedMemory();
            if (sharedMemory == null) {
                return null;
            }
            ByteBuffer mapReadOnly = sharedMemory.mapReadOnly();
            byte[] bArr = new byte[mapReadOnly.limit() - mapReadOnly.position()];
            mapReadOnly.get(bArr);
            SharedMemory.unmap(mapReadOnly);
            AILog.i(TAG, "removeShareMemory: " + str + " success");
            return bArr;
        } catch (ErrnoException | IllegalArgumentException e) {
            it1.b(e, yxh.a("removeShareMemory: ", str, " failed. "), TAG);
            return null;
        }
    }

    public void restoreParcelableFrameUnit(FrameUnit frameUnit) {
        for (FrameUnit frameUnit2 : this.mFrameUnitList) {
            if (frameUnit2.getUUID().equals(frameUnit.getUUID())) {
                AILog.d(TAG, "restoreParcelableFrameUnit: tag = " + frameUnit2.getTag());
                frameUnit2.restoreFrameUnit(frameUnit);
                return;
            }
        }
    }

    public void setErrorCode(ErrorCode errorCode) {
        this.mParamPackage.setParam(ParamsKt.PARAM_KEY_ERROR_CODE, Integer.valueOf(errorCode.value()));
    }

    public void setErrorMessage(String str) {
        this.mParamPackage.setParam(ParamsKt.PARAM_KEY_ERROR_MESSAGE, str);
    }

    public void setFrameUnit(int i, FrameUnit frameUnit) {
        if (i == this.mFrameUnitList.size()) {
            this.mFrameUnitList.add(frameUnit);
        } else if (i < this.mFrameUnitList.size() && i >= 0) {
            this.mFrameUnitList.set(i, frameUnit);
        }
    }

    public void setIntErrorCode(int i) {
        this.mParamPackage.setParam(ParamsKt.PARAM_KEY_ERROR_CODE, Integer.valueOf(i));
    }

    public void setJsonResultParam(String str) {
        this.mParamPackage.setParamStr("package::json_result", str);
    }

    public <E> void setParam(String str, E e) {
        this.mParamPackage.setParam(str, e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.mFrameUnitList);
        parcel.writeMap(this.mParamPackage.getParamMap());
        parcel.writeMap(this.mBigDataMap);
        parcel.writeBundle(this.mParamPackage.getParamExtra());
    }

    private ShareMemoryHolder moveBigDataToShareMemory(String str, ShareMemoryHolder shareMemoryHolder) {
        String paramStr = this.mParamPackage.getParamStr(str);
        if (paramStr == null) {
            AILog.d(TAG, "moveBigStringToShareMemory skip due to null");
            return null;
        }
        Charset charset = Charsets.UTF_8;
        int length = paramStr.getBytes(charset).length;
        if (((long) length) < DATA_SIZE_THRESHOLD.longValue()) {
            AILog.d(TAG, "moveBigStringToShareMemory " + str + " skip due to size " + length);
            return null;
        }
        this.mParamPackage.removeParamStr(str);
        if (shareMemoryHolder != null) {
            shareMemoryHolder.close();
        }
        ShareMemoryHolder createBigDataShareMemory = ShareMemoryHolder.createBigDataShareMemory(paramStr.getBytes(charset).length);
        if (createBigDataShareMemory == null) {
            AILog.e(TAG, "moveBigStringToShareMemory create failed");
            return null;
        }
        SharedMemory sharedMemory = createBigDataShareMemory.getSharedMemory();
        if (sharedMemory == null) {
            AILog.e(TAG, "moveBigStringToShareMemory share memory allocate failed");
            return null;
        }
        try {
            ByteBuffer mapReadWrite = sharedMemory.mapReadWrite();
            mapReadWrite.put(paramStr.getBytes(charset));
            AILog.d(TAG, "move " + str + " to share memory with " + length);
            SharedMemory.unmap(mapReadWrite);
            return createBigDataShareMemory;
        } catch (ErrnoException | IllegalArgumentException e) {
            AILog.e(TAG, "moveBigStringToShareMemory", e);
            return null;
        }
    }

    public FramePackage(String str) {
        this.mFrameUnitList = new ArrayList();
        ParamPackage paramPackage = new ParamPackage();
        this.mParamPackage = paramPackage;
        this.mBigDataMap = new HashMap();
        paramPackage.setParam("package::config_uuid", str);
    }

    public FramePackage(Parcel parcel) {
        this.mFrameUnitList = new ArrayList();
        this.mParamPackage = new ParamPackage();
        this.mBigDataMap = new HashMap();
        readFromParcel(parcel);
    }
}
