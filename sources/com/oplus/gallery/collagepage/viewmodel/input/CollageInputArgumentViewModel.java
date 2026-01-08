package com.oplus.gallery.collagepage.viewmodel.input;

import com.oplus.aiunit.vision.fue;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageInputArgumentViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageInputArgumentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageInputArgumentViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageInputArgumentViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f13883a;
    public fue f;
    public long g;
    public final MutableStateFlow<CollageType> b = StateFlowKt.MutableStateFlow(CollageType.Image);
    public final MutableStateFlow<List<fue>> c = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    public final MutableStateFlow<List<Long>> d = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    public final MutableStateFlow<Boolean> e = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public int h = -1;

    /* compiled from: CollageInputArgumentViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/input/CollageInputArgumentViewModel$CollageType;", "", "(Ljava/lang/String;I)V", "LivePhoto", "Image", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class CollageType extends Enum<CollageType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CollageType[] $VALUES;
        public static final CollageType LivePhoto = new CollageType("LivePhoto", 0);
        public static final CollageType Image = new CollageType("Image", 1);

        private static final /* synthetic */ CollageType[] $values() {
            return new CollageType[]{LivePhoto, Image};
        }

        static {
            CollageType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CollageType(String str, int i) {
        }

        public static EnumEntries<CollageType> getEntries() {
            return $ENTRIES;
        }

        public static CollageType valueOf(String str) {
            return (CollageType) Enum.valueOf(CollageType.class, str);
        }

        public static CollageType[] values() {
            return (CollageType[]) $VALUES.clone();
        }
    }

    public CollageInputArgumentViewModel(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f13883a = collageViewModel;
    }
}
