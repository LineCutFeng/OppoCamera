package com.oplus.gallery.framework.abilities.hardware;

import android.content.Context;
import android.view.Display;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IHardwareAbility.kt */
/* loaded from: classes9.dex */
public interface IDisplay {

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IDisplay$DualDisplayStatus;", "", "(Ljava/lang/String;I)V", "DEFAULT", "DUAL_ON", "SEC_ON", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DualDisplayStatus extends Enum<DualDisplayStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DualDisplayStatus[] $VALUES;
        public static final DualDisplayStatus DEFAULT = new DualDisplayStatus("DEFAULT", 0);
        public static final DualDisplayStatus DUAL_ON = new DualDisplayStatus("DUAL_ON", 1);
        public static final DualDisplayStatus SEC_ON = new DualDisplayStatus("SEC_ON", 2);

        private static final /* synthetic */ DualDisplayStatus[] $values() {
            return new DualDisplayStatus[]{DEFAULT, DUAL_ON, SEC_ON};
        }

        static {
            DualDisplayStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DualDisplayStatus(String str, int i) {
        }

        public static EnumEntries<DualDisplayStatus> getEntries() {
            return $ENTRIES;
        }

        public static DualDisplayStatus valueOf(String str) {
            return (DualDisplayStatus) Enum.valueOf(DualDisplayStatus.class, str);
        }

        public static DualDisplayStatus[] values() {
            return (DualDisplayStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* loaded from: classes9.dex */
    public static abstract class a {

        /* compiled from: IHardwareAbility.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.IDisplay$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0788a extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0788a f14136a = new C0788a();
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final b f14137a = new b();
        }

        /* compiled from: IHardwareAbility.kt */
        /* loaded from: classes9.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final c f14138a = new c();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a(a aVar);
    }

    void a(PhotoReactiveFoldViewModel.h hVar);

    Boolean b(DualDisplayStatus dualDisplayStatus);

    void c(PhotoReactiveFoldViewModel.h hVar);

    a d();

    Float e(Context context);

    Display f();

    Display g();
}
