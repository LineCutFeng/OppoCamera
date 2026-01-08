package com.oplus.gallery.framework.abilities.scan.memories;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mtc;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.svc;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.scan.memories.item.BabyMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.BirthdayMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.DayLastYearMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.FestivalMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastMonthMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastThreeMonthMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastThreeWeekMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastTwoWeekMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastWeekMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.LastYearFestivalMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.OneDayMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.OneYearMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.PetMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.SinglePersonFaceMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.ThreePersonMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.TwoPersonFaceMemories;
import com.oplus.gallery.framework.abilities.scan.memories.item.WeddingMemories;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes9.dex */
public enum MemoriesFactory {
    INSTANCE;
    
    private static final int BABY_MEMORIES_NORMAL_PRIORITY = 8;
    private static final int BIRTHDAY_MEMORIES_HIGH_PRIORITY = 1;
    private static final int BIRTHDAY_MEMORIES_NORMAL_PRIORITY = 14;
    private static final int DAY_LAST_YEAR_MEMORIES_HIGH_PRIORITY = 6;
    private static final int FESTIVAL_MEMORIES_HIGH_PRIORITY = 3;
    private static final int FESTIVAL_MEMORIES_NORMAL_PRIORITY = 15;
    private static final int LAST_MONTH_MEMORIES_NORMAL_PRIORITY = 5;
    private static final int LAST_THREE_MONTH_MEMORIES_NORMAL_PRIORITY = 6;
    private static final int LAST_THREE_WEEK_MEMORIES_NORMAL_PRIORITY = 4;
    private static final int LAST_TWO_WEEK_MEMORIES_NORMAL_PRIORITY = 3;
    private static final int LAST_WEEK_MEMORIES_NORMAL_PRIORITY = 2;
    private static final int LAST_YEAR_FESTIVAL_MEMORIES_HIGH_PRIORITY = 4;
    private static final int ONE_DAY_MEMORIES_NORMAL_PRIORITY = 1;
    private static final int ONE_YEAR_MEMORIES_HIGH_PRIORITY = 5;
    private static final int ONE_YEAR_MEMORIES_NORMAL_PRIORITY = 12;
    private static final int PET_MEMORIES_NORMAL_PRIORITY = 16;
    private static final int SINGLE_PERSON_FACE_MEMORIES_NORMAL_PRIORITY = 9;
    private static final String TAG = "MemoriesFactory";
    private static final int THREE_PERSON_MEMORIES_NORMAL_PRIORITY = 11;
    private static final int TRAVEL_MEMORIES_NORMAL_PRIORITY = 7;
    private static final int TWO_PERSON_FACE_MEMORIES_NORMAL_PRIORITY = 10;
    private static final int WEDDING_MEMORIES_HIGH_PRIORITY = 2;
    private static final int WEDDING_MEMORIES_NORMAL_PRIORITY = 13;
    private ArrayList<mtc> mConfigInfos;
    private Context mContext;

    MemoriesFactory() {
        Context context = zt4.f13129a;
        this.mContext = context;
        loadConfigInfo(context);
    }

    private Memories createMemories(String str) {
        Memories memories = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(Context.class);
                declaredConstructor.setAccessible(true);
                Object newInstance = declaredConstructor.newInstance(this.mContext);
                if (newInstance instanceof Memories) {
                    memories = (Memories) newInstance;
                }
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                kg8.I(TAG, "createGalleryScan error e =" + e.getMessage());
            }
        }
        kg8.d(TAG, "createMemories memories  =" + memories);
        return memories;
    }

    private ArrayList<Memories> filterMemories(ArrayList<Memories> arrayList) {
        Collections.sort(arrayList);
        ArrayList<Memories> arrayList2 = new ArrayList<>();
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            Memories memories = arrayList.get(i2);
            if (memories.getHighPriority() > 0) {
                arrayList2.add(memories);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Context context = this.mContext;
        boolean z = svc.f10098a;
        int d = r8j.d(context, null, "pref_last_memories_created_group_type_key", -1);
        hx2.b("filterMemories lastGroupId  =", d, TAG);
        while (i < arrayList.size()) {
            Memories memories2 = arrayList.get(i);
            if (memories2.getMemoriesGroupType() > d) {
                arrayList2.add(memories2);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    private void loadConfigInfo(Context context) {
        ArrayList<mtc> arrayList = new ArrayList<>();
        this.mConfigInfos = arrayList;
        arrayList.add(new mtc(BirthdayMemories.class.getName(), 4, 1, -1));
        this.mConfigInfos.add(new mtc(WeddingMemories.class.getName(), 4, 2, -1));
        this.mConfigInfos.add(new mtc(FestivalMemories.class.getName(), 4, 3, -1));
        this.mConfigInfos.add(new mtc(LastYearFestivalMemories.class.getName(), 4, 4, -1));
        this.mConfigInfos.add(new mtc(OneYearMemories.class.getName(), 4, 5, -1));
        this.mConfigInfos.add(new mtc(DayLastYearMemories.class.getName(), 4, 6, -1));
        if (ps7.l()) {
            this.mConfigInfos.add(new mtc(OneDayMemories.class.getName(), 1, -1, 1));
        }
        this.mConfigInfos.add(new mtc(LastWeekMemories.class.getName(), 1, -1, 2));
        this.mConfigInfos.add(new mtc(LastTwoWeekMemories.class.getName(), 1, -1, 3));
        this.mConfigInfos.add(new mtc(LastThreeWeekMemories.class.getName(), 1, -1, 4));
        this.mConfigInfos.add(new mtc(LastMonthMemories.class.getName(), 1, -1, 5));
        this.mConfigInfos.add(new mtc(LastThreeMonthMemories.class.getName(), 1, -1, 6));
        if (ps7.l()) {
            this.mConfigInfos.add(new mtc(TravelMemories.class.getName(), 2, -1, 7));
        }
        this.mConfigInfos.add(new mtc(BabyMemories.class.getName(), 3, -1, 8));
        this.mConfigInfos.add(new mtc(SinglePersonFaceMemories.class.getName(), 3, -1, 9));
        this.mConfigInfos.add(new mtc(TwoPersonFaceMemories.class.getName(), 3, -1, 10));
        this.mConfigInfos.add(new mtc(ThreePersonMemories.class.getName(), 3, -1, 11));
        this.mConfigInfos.add(new mtc(OneYearMemories.class.getName(), 4, -1, 12));
        this.mConfigInfos.add(new mtc(WeddingMemories.class.getName(), 4, -1, 13));
        this.mConfigInfos.add(new mtc(BirthdayMemories.class.getName(), 4, -1, 14));
        this.mConfigInfos.add(new mtc(FestivalMemories.class.getName(), 4, -1, 15));
        this.mConfigInfos.add(new mtc(PetMemories.class.getName(), 5, -1, 16));
    }

    public ArrayList<Memories> getAllMemories() {
        ArrayList<Memories> arrayList = new ArrayList<>();
        Iterator<mtc> it = this.mConfigInfos.iterator();
        while (it.hasNext()) {
            mtc next = it.next();
            Memories createMemories = createMemories(next.f7326a);
            if (createMemories != null) {
                createMemories.setMemoriesGroupType(next.b);
                createMemories.setNormalPriority(next.d);
                createMemories.setHighPriority(next.c);
                createMemories.setMemoriesName(puc.a(this.mContext, createMemories.getNameType(), null));
                arrayList.add(createMemories);
            }
        }
        return filterMemories(arrayList);
    }
}
