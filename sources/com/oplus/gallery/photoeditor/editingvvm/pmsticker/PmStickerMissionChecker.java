package com.oplus.gallery.photoeditor.editingvvm.pmsticker;

import android.net.Uri;
import android.provider.Settings;
import com.oplus.aiunit.vision.dn9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: PmStickerMissionChecker.kt */
/* loaded from: classes10.dex */
public final class PmStickerMissionChecker {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14969a = new a();
    public static Function0<Unit> b;

    /* compiled from: PmStickerMissionChecker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerMissionChecker$Mission;", "", "settingName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSettingName", "()Ljava/lang/String;", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "GAME", "CHARGE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Mission extends Enum<Mission> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mission[] $VALUES;
        private final String settingName;
        public static final Mission GAME = new Mission("GAME", 0, "game_task_status");
        public static final Mission CHARGE = new Mission("CHARGE", 1, "charge_task_status");

        private static final /* synthetic */ Mission[] $values() {
            return new Mission[]{GAME, CHARGE};
        }

        static {
            Mission[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mission(String str, int i, String str2) {
            this.settingName = str2;
        }

        public static EnumEntries<Mission> getEntries() {
            return $ENTRIES;
        }

        public static Mission valueOf(String str) {
            return (Mission) Enum.valueOf(Mission.class, str);
        }

        public static Mission[] values() {
            return (Mission[]) $VALUES.clone();
        }

        public final String getSettingName() {
            return this.settingName;
        }

        public final Uri getUri() {
            return Settings.Global.getUriFor(this.settingName);
        }
    }

    /* compiled from: PmStickerMissionChecker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends dn9 {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Function0<Unit> function0 = PmStickerMissionChecker.b;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
