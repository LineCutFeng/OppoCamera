package com.oplus.gallery.business_lib.seniorpicked.layout.data;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: PickedDayTypesettingConfig.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 A2\u00020\u0001:\u0002ABB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0002J\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\bJ,\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0007J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H\u0002J\u0016\u0010$\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u001e\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bJ\u0016\u0010(\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bJ\u0012\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0016\u0010*\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010,\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0006\u0010-\u001a\u00020\bJ\b\u0010.\u001a\u00020\u001aH\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002J\b\u00102\u001a\u00020+H\u0002J\u0012\u00103\u001a\u0004\u0018\u00010+2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u00104\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\n\u00105\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u00106\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0018\u00107\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0018\u00108\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u000e\u0010:\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010;\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\bJJ\u0010<\u001a\u00020=2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\b\u0002\u0010?\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\tJ\u0018\u0010@\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005`\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R'\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u00048BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR6\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0007j\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004`\tX\u0004¢\u0006\u0002\n\u0000R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00048BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\r¨\u0006C"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/PickedDayTypesettingConfig;", "", "()V", "bodyTemplateList", "", "Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/GridTemplate;", "extraTemplateMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "headTemplate", "highScoreGridIndexInBody", "getHighScoreGridIndexInBody", "()Ljava/util/List;", "highScoreGridIndexInBody$delegate", "Lkotlin/Lazy;", "highScoreGridIndexInExtra", "highScoreGridIndexInHead", "getHighScoreGridIndexInHead", "highScoreGridIndexInHead$delegate", "beforeFirstHighScoreGrid", "", "index", "indexOfFirstHighScoreGrid", "findFirstItemBelowByOffset", "offset", "", GalleryOpenProvider.COLUMN_COUNT, "findHighScoreIndex", "indexRange", "Lkotlin/ranges/IntRange;", "highScoreIndexList", "findIndexByType", "template", "gripTypeList", "", "findIndexOfHighScoreGrid", "findItemIndexByLayoutPosition", "rx", "ry", "findLastItemAboveByOffset", "getFootTemplate", "getGrid", "Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/Grid;", "getGridCountOfFootTemplate", "getGridCountOfLoopTemplate", "getHeadTemplateHeight", "getIndexInTemplate", "getIndexOfHighScoreGridInFootTemplate", "getIndexOfHighScoreGridInLoopTemplate", "getInvalidGrid", "getLastGridOfLoopTemplate", "getLastIndexOfLastLoopTemplate", "getLoopTemplate", "getLoopTimes", "getLoopTimesBeforeIndex", "getTemplateType", "Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/PickedDayTypesettingConfig$TemplateType;", "getTotalHeight", "hasHighScoreGrid", "initialize", "", "templateArray", "customTemplateMap", "isIndexInFootTemplate", "Companion", "TemplateType", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PickedDayTypesettingConfig {
    public static final Companion Companion = new Companion(null);
    public static final int INDEX_FIRST_HIGH_SCORE_GRID = 0;
    public static final int INDEX_SECOND_HIGH_SCORE_GRID = 1;
    public static final int INVALID_INDEX = -1;
    private static final int LOOP_TEMPLATE_INDEX = 0;
    private static final String TAG = "PickedDayTypesettingConfig";
    private GridTemplate headTemplate = new GridTemplate();
    private List<GridTemplate> bodyTemplateList = new ArrayList();
    private final Lazy highScoreGridIndexInHead$delegate = LazyKt.lazy(PickedDayTypesettingConfig$highScoreGridIndexInHead$2.INSTANCE);
    private final Lazy highScoreGridIndexInBody$delegate = LazyKt.lazy(PickedDayTypesettingConfig$highScoreGridIndexInBody$2.INSTANCE);
    private final HashMap<Integer, List<Integer>> highScoreGridIndexInExtra = new HashMap<>();
    private HashMap<Integer, GridTemplate> extraTemplateMap = new HashMap<>();

    /* compiled from: PickedDayTypesettingConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/PickedDayTypesettingConfig$Companion;", "", "()V", "INDEX_FIRST_HIGH_SCORE_GRID", "", "INDEX_SECOND_HIGH_SCORE_GRID", "INVALID_INDEX", "LOOP_TEMPLATE_INDEX", "TAG", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: PickedDayTypesettingConfig.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/PickedDayTypesettingConfig$TemplateType;", "", "(Ljava/lang/String;I)V", "HEAD", "LOOP", "FOOT", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class TemplateType extends Enum<TemplateType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TemplateType[] $VALUES;
        public static final TemplateType HEAD = new TemplateType("HEAD", 0);
        public static final TemplateType LOOP = new TemplateType("LOOP", 1);
        public static final TemplateType FOOT = new TemplateType("FOOT", 2);

        private static final /* synthetic */ TemplateType[] $values() {
            return new TemplateType[]{HEAD, LOOP, FOOT};
        }

        static {
            TemplateType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TemplateType(String str, int i) {
        }

        public static EnumEntries<TemplateType> getEntries() {
            return $ENTRIES;
        }

        public static TemplateType valueOf(String str) {
            return (TemplateType) Enum.valueOf(TemplateType.class, str);
        }

        public static TemplateType[] values() {
            return (TemplateType[]) $VALUES.clone();
        }
    }

    /* compiled from: PickedDayTypesettingConfig.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateType.values().length];
            try {
                iArr[TemplateType.LOOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateType.FOOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean beforeFirstHighScoreGrid(int i, int i2) {
        if (getIndexInTemplate(i) <= i2) {
            return true;
        }
        return false;
    }

    private final List<Integer> findIndexByType(GridTemplate gridTemplate, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<Grid> it = gridTemplate.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (ArraysKt.contains(iArr, it.next().getType())) {
                arrayList.add(Integer.valueOf(i));
            }
            i = i2;
        }
        return arrayList;
    }

    private final GridTemplate getFootTemplate(int i) {
        int indexInTemplate = getIndexInTemplate(i);
        if (indexInTemplate != 0) {
            return this.bodyTemplateList.get(indexInTemplate);
        }
        return null;
    }

    private final int getGridCountOfFootTemplate(int i) {
        GridTemplate footTemplate = getFootTemplate(i);
        if (footTemplate != null) {
            return footTemplate.size();
        }
        return 0;
    }

    private final float getHeadTemplateHeight() {
        GridTemplate gridTemplate = this.headTemplate;
        Grid grid = gridTemplate.get(gridTemplate.size() - 1);
        Intrinsics.checkNotNullExpressionValue(grid, "get(...)");
        Grid grid2 = grid;
        return grid2.getHeight() + grid2.getY();
    }

    private final List<List<Integer>> getHighScoreGridIndexInBody() {
        return (List) this.highScoreGridIndexInBody$delegate.getValue();
    }

    private final List<Integer> getHighScoreGridIndexInHead() {
        return (List) this.highScoreGridIndexInHead$delegate.getValue();
    }

    private final int getIndexInTemplate(int i) {
        if (i < this.headTemplate.size()) {
            return i;
        }
        int gridCountOfLoopTemplate = getGridCountOfLoopTemplate();
        if (gridCountOfLoopTemplate > 0) {
            return (i - this.headTemplate.size()) % gridCountOfLoopTemplate;
        }
        return i - this.headTemplate.size();
    }

    private final List<Integer> getIndexOfHighScoreGridInFootTemplate(int i) {
        return getHighScoreGridIndexInBody().get(getIndexInTemplate(i));
    }

    private final List<Integer> getIndexOfHighScoreGridInLoopTemplate() {
        return getHighScoreGridIndexInBody().get(0);
    }

    private final Grid getInvalidGrid() {
        return new Grid(0, 0.0f, 0.0f);
    }

    private final Grid getLastGridOfLoopTemplate(int i) {
        if (i < getGridCountOfLoopTemplate() + this.headTemplate.size() || this.extraTemplateMap.keySet().contains(Integer.valueOf(i))) {
            return null;
        }
        GridTemplate gridTemplate = this.bodyTemplateList.get(0);
        return gridTemplate.get(gridTemplate.size() - 1);
    }

    private final int getLastIndexOfLastLoopTemplate(int i) {
        return (i - getGridCountOfFootTemplate(i)) - 1;
    }

    private final GridTemplate getLoopTemplate() {
        if (this.bodyTemplateList.isEmpty()) {
            return null;
        }
        return this.bodyTemplateList.get(0);
    }

    private final int getLoopTimes(int i) {
        int size = (i - this.headTemplate.size()) - getGridCountOfFootTemplate(i);
        int gridCountOfLoopTemplate = getGridCountOfLoopTemplate();
        if (size <= 0 || gridCountOfLoopTemplate <= 0) {
            return 0;
        }
        return size / gridCountOfLoopTemplate;
    }

    private final int getLoopTimesBeforeIndex(int i, int i2) {
        int loopTimes = getLoopTimes(i);
        if (loopTimes <= 0) {
            return 0;
        }
        int size = (i2 - this.headTemplate.size()) / getGridCountOfLoopTemplate();
        if (loopTimes < size) {
            return loopTimes;
        }
        return size;
    }

    private final TemplateType getTemplateType(int i, int i2) {
        if (i < this.headTemplate.size()) {
            return TemplateType.HEAD;
        }
        if (i > getLastIndexOfLastLoopTemplate(i2)) {
            return TemplateType.FOOT;
        }
        return TemplateType.LOOP;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.seniorpicked.layout.data.PickedDayTypesettingConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initialize$default(PickedDayTypesettingConfig pickedDayTypesettingConfig, GridTemplate gridTemplate, List list, HashMap hashMap, int i, Object obj) {
        if ((i & 4) != 0) {
            hashMap = null;
        }
        pickedDayTypesettingConfig.initialize(gridTemplate, list, hashMap);
    }

    private final boolean isIndexInFootTemplate(int i, int i2) {
        if (i >= i2 - getGridCountOfFootTemplate(i2)) {
            return true;
        }
        return false;
    }

    public final int findFirstItemBelowByOffset(float f, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            Grid grid = getGrid(i2, i);
            if (grid.getHeight() + grid.getY() > f) {
                return i2;
            }
        }
        return 0;
    }

    @VisibleForTesting
    public final List<Integer> findHighScoreIndex(IntRange intRange, int i, List<Integer> list) {
        Intrinsics.checkNotNullParameter(intRange, "indexRange");
        Intrinsics.checkNotNullParameter(list, "highScoreIndexList");
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            int intValue = num.intValue();
            int first = intRange.getFirst();
            int last = intRange.getLast();
            int i2 = intValue + i;
            boolean z = false;
            if (first <= i2 && i2 <= last) {
                z = true;
            }
            if (z) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public final int findIndexOfHighScoreGrid(int i, int i2) {
        List<Integer> list;
        if (isIndexInFootTemplate(i, i2)) {
            list = getIndexOfHighScoreGridInFootTemplate(i2);
        } else {
            list = getIndexOfHighScoreGridInLoopTemplate();
        }
        if (list.isEmpty()) {
            return -1;
        }
        if (beforeFirstHighScoreGrid(i, list.get(0).intValue())) {
            return list.get(0).intValue();
        }
        if (list.size() > 1) {
            return list.get(1).intValue() - (getGridCountOfLoopTemplate() / 2);
        }
        return -1;
    }

    public final int findItemIndexByLayoutPosition(float f, float f2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            Grid grid = getGrid(i2, i);
            if (grid.getX() <= f && grid.getY() <= f2) {
                if (grid.getWidth() + grid.getX() > f) {
                    if (grid.getHeight() + grid.getY() > f2) {
                        return i2;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0;
    }

    public final int findLastItemAboveByOffset(float f, int i) {
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (getGrid(i2, i).getY() < f) {
                return i2;
            }
        }
        return 0;
    }

    public final Grid getGrid(int i, int i2) {
        GridTemplate footTemplate;
        float f;
        int i3 = i2 - 1;
        Grid grid = null;
        if (i3 < 0 || i3 < i || i < 0) {
            kg8.o(TAG, nx9.a("getGrid ", i, ", ", i2, ", Param error."), null);
            return getInvalidGrid();
        }
        GridTemplate gridTemplate = this.extraTemplateMap.get(Integer.valueOf(i2));
        if (gridTemplate != null) {
            if (gridTemplate.size() > i) {
                Grid grid2 = gridTemplate.get(i);
                Intrinsics.checkNotNull(grid2);
                return grid2;
            }
            kg8.o(TAG, nx9.a("getGrid ", i, ", ", i2, ", extraTemplate error."), null);
            return getInvalidGrid();
        } else if (i < this.headTemplate.size()) {
            Grid grid3 = this.headTemplate.get(i);
            Intrinsics.checkNotNullExpressionValue(grid3, "get(...)");
            return Grid.copy$default(grid3, 0, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
        } else {
            Grid grid4 = new Grid(0, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
            grid4.setY(grid4.getY() + getHeadTemplateHeight());
            int loopTimesBeforeIndex = getLoopTimesBeforeIndex(i2, i);
            if (loopTimesBeforeIndex > 0) {
                Grid lastGridOfLoopTemplate = getLastGridOfLoopTemplate(i2);
                float y = grid4.getY();
                float f2 = (float) loopTimesBeforeIndex;
                float f3 = 0.0f;
                if (lastGridOfLoopTemplate != null) {
                    f = lastGridOfLoopTemplate.getY();
                } else {
                    f = 0.0f;
                }
                if (lastGridOfLoopTemplate != null) {
                    f3 = lastGridOfLoopTemplate.getHeight();
                }
                grid4.setY(((f + f3) * f2) + y);
            }
            int i4 = WhenMappings.$EnumSwitchMapping$0[getTemplateType(i, i2).ordinal()];
            if (i4 == 1) {
                int gridCountOfLoopTemplate = getGridCountOfLoopTemplate();
                GridTemplate loopTemplate = getLoopTemplate();
                if (gridCountOfLoopTemplate <= 0 || loopTemplate == null) {
                    return getInvalidGrid();
                }
                grid = loopTemplate.get((i - this.headTemplate.size()) % gridCountOfLoopTemplate);
            } else if (i4 == 2 && (footTemplate = getFootTemplate(i2)) != null) {
                grid = footTemplate.get(i - (getLastIndexOfLastLoopTemplate(i2) + 1));
            }
            if (grid != null) {
                grid4.setWidth(grid.getWidth());
                grid4.setHeight(grid.getHeight());
                grid4.setX(grid.getX() + grid4.getX());
                grid4.setY(grid.getY() + grid4.getY());
                grid4.setType(grid.getType());
            }
            return grid4;
        }
    }

    public final int getGridCountOfLoopTemplate() {
        GridTemplate loopTemplate = getLoopTemplate();
        if (loopTemplate != null) {
            return loopTemplate.size();
        }
        return 0;
    }

    public final float getTotalHeight(int i) {
        if (i < 1) {
            kg8.o(TAG, "getTotalHeight " + i + ", Param error.", null);
            return 0.0f;
        }
        Grid grid = getGrid(i - 1, i);
        return grid.getHeight() + grid.getY();
    }

    public final boolean hasHighScoreGrid(int i) {
        if ((!getIndexOfHighScoreGridInFootTemplate(i).isEmpty()) || getLoopTimes(i) > 0) {
            return true;
        }
        return false;
    }

    public final void initialize(GridTemplate gridTemplate, List<GridTemplate> list, HashMap<Integer, GridTemplate> hashMap) {
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder();
        if (gridTemplate != null) {
            num = Integer.valueOf(gridTemplate.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("   ");
        if (list != null) {
            num2 = Integer.valueOf(list.size());
        } else {
            num2 = null;
        }
        yn.c(sb, num2, TAG, null);
        int[] iArr = {1, 2};
        if (gridTemplate != null) {
            this.headTemplate = gridTemplate;
            getHighScoreGridIndexInHead().addAll(findIndexByType(gridTemplate, iArr));
        }
        if (list != null) {
            this.bodyTemplateList = list;
            for (GridTemplate gridTemplate2 : list) {
                getHighScoreGridIndexInBody().add(findIndexByType(gridTemplate2, iArr));
            }
        }
        if (hashMap != null) {
            this.extraTemplateMap = hashMap;
            for (Map.Entry<Integer, GridTemplate> entry : hashMap.entrySet()) {
                this.highScoreGridIndexInExtra.put(entry.getKey(), findIndexByType(entry.getValue(), iArr));
            }
        }
    }

    public final List<Integer> findHighScoreIndex(IntRange intRange, int i) {
        int gridCountOfLoopTemplate;
        int first;
        int min;
        Intrinsics.checkNotNullParameter(intRange, "indexRange");
        List<Integer> list = this.highScoreGridIndexInExtra.get(Integer.valueOf(i));
        if (list != null) {
            return findHighScoreIndex(intRange, 0, list);
        }
        ArrayList arrayList = new ArrayList();
        if (intRange.getFirst() <= this.headTemplate.size() - 1) {
            arrayList.addAll(findHighScoreIndex(intRange, 0, getHighScoreGridIndexInHead()));
        }
        if (intRange.getLast() <= this.headTemplate.size() - 1) {
            return arrayList;
        }
        int loopTimes = getLoopTimes(i);
        if (loopTimes <= 0) {
            arrayList.addAll(findHighScoreIndex(intRange, this.headTemplate.size(), getIndexOfHighScoreGridInFootTemplate(i)));
            return arrayList;
        }
        int lastIndexOfLastLoopTemplate = getLastIndexOfLastLoopTemplate(i);
        if (intRange.getFirst() <= lastIndexOfLastLoopTemplate && (first = (intRange.getFirst() - this.headTemplate.size()) / (gridCountOfLoopTemplate = getGridCountOfLoopTemplate())) <= (min = (Math.min(intRange.getLast(), lastIndexOfLastLoopTemplate) - this.headTemplate.size()) / gridCountOfLoopTemplate)) {
            while (true) {
                arrayList.addAll(findHighScoreIndex(intRange, (first * gridCountOfLoopTemplate) + this.headTemplate.size(), getIndexOfHighScoreGridInLoopTemplate()));
                if (first == min) {
                    break;
                }
                first++;
            }
        }
        if (intRange.getLast() > lastIndexOfLastLoopTemplate) {
            arrayList.addAll(findHighScoreIndex(intRange, (getGridCountOfLoopTemplate() * loopTimes) + this.headTemplate.size(), getIndexOfHighScoreGridInFootTemplate(i)));
        }
        return arrayList;
    }
}
