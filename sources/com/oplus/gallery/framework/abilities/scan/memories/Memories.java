package com.oplus.gallery.framework.abilities.scan.memories;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.avc;
import com.oplus.aiunit.vision.cmd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.pie;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sej;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zhb;
import com.oplus.gallery.framework.abilities.scan.R$string;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public abstract class Memories implements Comparable<Memories> {
    private static final String SCENE_SCANNER_NOT_CREATE = "MemoriesScanner_NotCreate_";
    private static final String SCENE_SCANNER_NOT_PREPARE = "MemoriesScanner_NotPrepare_";
    private static final String SCENE_SCANNER_NOT_READY = "MemoriesScanner_NotReady_";
    private static final String SCENE_SCANNER_NOT_SCAN = "MemoriesScanner_NotScan_";
    protected static final String STOP_REASON_CREATED_IN_DATE_RANGE = "_CreatedInDateRange";
    private static final String STOP_REASON_CREATE_EMPTY = "_CreateEmpty";
    private static final String STOP_REASON_CREATE_FAILED = "_CreateFailed";
    protected static final String STOP_REASON_DATE_RANGE_NULL = "_DateRangeNull";
    protected static final String STOP_REASON_NOT_BEFORE_TODAY = "_NotBeforeToday";
    protected static final String STOP_REASON_OVER_SIZE = "_OverSize";
    private static final String STOP_REASON_PROCESS_FEATURE_IS_NULL = "_ProcessFeatureIsNull";
    private static final String STOP_REASON_PROCESS_IMAGE_LIST_EMPTY = "_ProcessImageListEmpty";
    private static final String STOP_REASON_PROCESS_LIST_EMPTY = "_ProcessListEmpty";
    protected static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "_ScanSizeNotEnough";
    private static final String TAG = "Memories";
    protected final Context mContext;
    protected List<qlc> mMediaItemList;
    private String mMemoriesName;
    protected int mMemoriesPicMin;
    protected String mStopReason;
    protected String mStopSubReason;
    protected int mInVideoPicMin = 15;
    protected int mInVideoPicMax = 40;
    private int mMemoriesGroupType = -1;
    private int mHighPriority = -1;
    private int mNormalPriority = -1;
    private boolean mInterrupt = false;
    private List<Integer> mLabelFilterIdList = new ArrayList();

    public Memories(Context context) {
        this.mMemoriesPicMin = 30;
        this.mContext = context;
        this.mMemoriesPicMin = pie.b("memories_pic_count_min");
        Iterator it = pie.a().c.iterator();
        while (it.hasNext()) {
            int d = zhb.d((String) it.next());
            if (d != -1) {
                this.mLabelFilterIdList.add(Integer.valueOf(d));
            }
        }
    }

    public static int getIntOptimalConfig(String str) {
        return pie.b(str);
    }

    public static List<qlc> getNewListIfTooMany(List<qlc> list) {
        int intOptimalConfig = getIntOptimalConfig("memories_pic_count_max");
        int size = list.size();
        if (size <= intOptimalConfig) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Random random = new Random();
        int i = 0;
        while (i < intOptimalConfig) {
            int nextInt = random.nextInt(size);
            if (!hashSet.contains(Integer.valueOf(nextInt))) {
                hashSet.add(Integer.valueOf(nextInt));
                arrayList.add(list.get(nextInt));
                i++;
            }
        }
        kg8.d(TAG, "getNewListIfTooMany, new list size=" + arrayList.size() + ", origin list size=" + size);
        return arrayList;
    }

    private String getStopScene(String str) {
        StringBuilder a2 = wdo.a(str);
        a2.append(this.mStopReason);
        return a2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showNotification$0(String str, Bitmap bitmap, String[] strArr, int i, int i2, int i3, int i4, String str2, Notification.Builder builder) {
        String string = this.mContext.getString(R$string.scan_notification_memories_title);
        builder.setContentTitle(string).setContentText(str).setTicker(string).setLargeIcon(bitmap).setWhen(System.currentTimeMillis()).setAutoCancel(true).setShowWhen(true);
        Intent intent = new Intent(strArr[i - 1]);
        intent.setPackage(this.mContext.getPackageName());
        intent.putExtra("key_memories_set_id", i2);
        intent.putExtra("key_memories_title", str);
        intent.putExtra("key_memories_type", i3);
        intent.putExtra("key_memories_count", i4);
        intent.putExtra("key_memories_sub_title", str2);
        intent.putExtra("key_memories_from_notice", true);
        builder.setContentIntent(PendingIntent.getActivity(this.mContext, i2, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL));
        return null;
    }

    private void showNotification(String str, String str2, Bitmap bitmap, int i, int i2, int i3) {
        String[] strArr = (String[]) y11.a.G.getValue();
        int length = strArr.length;
        if (length <= 0) {
            sum.a("showNotification viewMemoriesAlbumActionsLen=", length, TAG, null);
        } else {
            cmd.b(this.mContext, "channelId", 1000, String.valueOf(i), new Function1(str, bitmap, strArr, length, i, i2, i3, str2) { // from class: com.oplus.aiunit.vision.jsc
                public final /* synthetic */ String b;
                public final /* synthetic */ Bitmap c;
                public final /* synthetic */ String[] d;
                public final /* synthetic */ int e;
                public final /* synthetic */ int f;
                public final /* synthetic */ int g;
                public final /* synthetic */ int h;
                public final /* synthetic */ String i;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                    this.h = r8;
                    this.i = r9;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Memories.this.lambda$showNotification$0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (Notification.Builder) obj);
                }
            });
        }
    }

    public abstract boolean createMemories();

    public boolean createMemories(List<qlc> list) {
        int i;
        if (list == null || list.isEmpty()) {
            this.mStopReason = getTag() + STOP_REASON_CREATE_EMPTY;
            return false;
        }
        kg8.B(TAG, "createMemories size:" + list.size() + ",type:" + getMemoriesId());
        ovc.b c = ovc.c(list);
        String memoriesName = getMemoriesName();
        int memoriesId = getMemoriesId();
        long j = c.f8241a;
        long j2 = c.b;
        int nameType = getNameType();
        try {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.f = new avc(j, memoriesId, memoriesName, j2, nameType);
            i = (int) ContentUris.parseId(aVar.a().a());
        } catch (Exception e) {
            kg8.M("MemoriesProviderHelper", e);
            i = -1;
        }
        if (i != -1) {
            return processMemoriesItems(i, list, c.f8241a, c.b);
        }
        kg8.I(TAG, "createMemories create memories failed!");
        this.mStopReason = getTag() + STOP_REASON_CREATE_FAILED;
        return false;
    }

    public boolean doScan(int i) {
        String str;
        kg8.d(TAG, "doScan, memories is: " + this);
        boolean isReadyContinue = isReadyContinue();
        if (isReadyContinue) {
            isReadyContinue = prepareMemories();
            if (!isReadyContinue) {
                str = getStopScene(SCENE_SCANNER_NOT_PREPARE);
            } else {
                str = null;
            }
            kg8.d(TAG, "doScan, prepareMemories result:" + isReadyContinue);
        } else {
            str = getStopScene(SCENE_SCANNER_NOT_READY);
        }
        if (isReadyContinue && isReadyContinue()) {
            isReadyContinue = scanMemories();
            if (!isReadyContinue) {
                str = getStopScene(SCENE_SCANNER_NOT_SCAN);
            }
            kg8.d(TAG, "doScan, scanMemories result:" + isReadyContinue);
        } else if (str != null) {
            str = getStopScene(SCENE_SCANNER_NOT_READY);
        }
        if (isReadyContinue && isReadyContinue()) {
            isReadyContinue = createMemories();
            if (!isReadyContinue) {
                str = getStopScene(SCENE_SCANNER_NOT_CREATE);
            }
            kg8.d(TAG, "doScan, createMemories result:" + isReadyContinue);
        } else if (str != null) {
            str = getStopScene(SCENE_SCANNER_NOT_READY);
        }
        if (!isReadyContinue) {
            sej.d(this.mContext, i, str);
        }
        return isReadyContinue;
    }

    public int getHighPriority() {
        return this.mHighPriority;
    }

    public List<Integer> getLabelFilterIdList() {
        return this.mLabelFilterIdList;
    }

    public int getMemoriesGroupType() {
        return this.mMemoriesGroupType;
    }

    public abstract int getMemoriesId();

    public String getMemoriesName() {
        return this.mMemoriesName;
    }

    public abstract int getNameType();

    public int getNormalPriority() {
        return this.mNormalPriority;
    }

    public abstract String getTag();

    public void interrupt() {
        kg8.d(TAG, "interrupt");
        this.mInterrupt = true;
    }

    public boolean isHighPriorityMemories() {
        if (this.mHighPriority != -1) {
            return true;
        }
        return false;
    }

    public boolean isReadyContinue() {
        if (this.mInterrupt || !an8.h(this.mContext, false, false)) {
            return false;
        }
        return true;
    }

    public boolean needShowNotification() {
        return false;
    }

    public abstract boolean prepareMemories();

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean processMemoriesItems(int r24, java.util.List<com.oplus.aiunit.vision.qlc> r25, long r26, long r28) {
        /*
        // Method dump skipped, instructions count: 727
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.Memories.processMemoriesItems(int, java.util.List, long, long):boolean");
    }

    public abstract boolean scanMemories();

    public void setHighPriority(int i) {
        this.mHighPriority = i;
    }

    public void setMemoriesGroupType(int i) {
        this.mMemoriesGroupType = i;
    }

    public void setMemoriesName(String str) {
        this.mMemoriesName = str;
    }

    public void setNormalPriority(int i) {
        this.mNormalPriority = i;
    }

    public int compareTo(Memories memories) {
        int normalPriority;
        int normalPriority2;
        if (getHighPriority() >= 0) {
            if (memories.getHighPriority() < 0) {
                return 1;
            }
            normalPriority = getHighPriority();
            normalPriority2 = memories.getHighPriority();
        } else if (memories.getHighPriority() >= 0 || getMemoriesGroupType() > memories.getMemoriesGroupType()) {
            return 1;
        } else {
            if (getMemoriesGroupType() != memories.getMemoriesGroupType()) {
                return -1;
            }
            normalPriority = getNormalPriority();
            normalPriority2 = memories.getNormalPriority();
        }
        return normalPriority - normalPriority2;
    }
}
