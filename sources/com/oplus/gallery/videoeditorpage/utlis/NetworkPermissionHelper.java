package com.oplus.gallery.videoeditorpage.utlis;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.StringRes;
import androidx.collection.ArrayMap;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nje;
import com.oplus.aiunit.vision.xx5;
import com.oplus.aiunit.vision.yx5;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NetworkPermissionHelper.kt */
/* loaded from: classes11.dex */
public final class NetworkPermissionHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f15696a = LazyKt.lazy(a.INSTANCE);
    public static er4 b;

    /* compiled from: NetworkPermissionHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/utlis/NetworkPermissionHelper$Scene;", "", "maxShowTimes", "", "(Ljava/lang/String;II)V", "getMaxShowTimes", "()I", "SONG_LIST", "SONG_ITEM_DOWNLOAD", "CAPTION_LIST", "CAPTION_ITEM_DOWNLOAD", "TRANSITION_LIST", "TRANSITION_ITEM_DOWNLOAD", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Scene extends Enum<Scene> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Scene[] $VALUES;
        private final int maxShowTimes;
        public static final Scene SONG_LIST = new Scene("SONG_LIST", 0, 1);
        public static final Scene SONG_ITEM_DOWNLOAD = new Scene("SONG_ITEM_DOWNLOAD", 1, Integer.MAX_VALUE);
        public static final Scene CAPTION_LIST = new Scene("CAPTION_LIST", 2, 1);
        public static final Scene CAPTION_ITEM_DOWNLOAD = new Scene("CAPTION_ITEM_DOWNLOAD", 3, Integer.MAX_VALUE);
        public static final Scene TRANSITION_LIST = new Scene("TRANSITION_LIST", 4, 1);
        public static final Scene TRANSITION_ITEM_DOWNLOAD = new Scene("TRANSITION_ITEM_DOWNLOAD", 5, Integer.MAX_VALUE);

        private static final /* synthetic */ Scene[] $values() {
            return new Scene[]{SONG_LIST, SONG_ITEM_DOWNLOAD, CAPTION_LIST, CAPTION_ITEM_DOWNLOAD, TRANSITION_LIST, TRANSITION_ITEM_DOWNLOAD};
        }

        static {
            Scene[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Scene(String str, int i, int i2) {
            this.maxShowTimes = i2;
        }

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        public final int getMaxShowTimes() {
            return this.maxShowTimes;
        }
    }

    /* compiled from: NetworkPermissionHelper.kt */
    @SourceDebugExtension({"SMAP\nNetworkPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkPermissionHelper.kt\ncom/oplus/gallery/videoeditorpage/utlis/NetworkPermissionHelper$sceneMap$2\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,144:1\n22#2:145\n*S KotlinDebug\n*F\n+ 1 NetworkPermissionHelper.kt\ncom/oplus/gallery/videoeditorpage/utlis/NetworkPermissionHelper$sceneMap$2\n*L\n38#1:145\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ArrayMap<Scene, Integer>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<Scene, Integer> invoke() {
            return new ArrayMap<>();
        }
    }

    public static void a() {
        kg8.b("NetworkPermissionHelper", 3, "hideRequestUseNetworkDialog");
        er4 er4 = b;
        if (er4 != null) {
            if (er4.f()) {
                er4.b();
            }
            b = null;
        }
    }

    public static void b(Context context, @StringRes int i, @StringRes int i2, Scene scene, Function0 function0, Function0 function02, Function0 function03) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = f15696a;
        Integer num = (Integer) ((ArrayMap) lazy.getValue()).getOrDefault(scene, 0);
        Intrinsics.checkNotNull(num);
        if (num.intValue() >= scene.getMaxShowTimes()) {
            kg8.b("NetworkPermissionHelper", 3, "showNetworkPermissionDialog: times=" + num + " ,scene=" + scene);
            if (function03 != null) {
                function03.invoke();
                return;
            }
            return;
        }
        kg8.b("NetworkPermissionHelper", 3, "showRequestUseNetworkDialog");
        a();
        er4.a aVar = new er4.a(context);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage(i2);
        cOUIAlertDialogBuilder.setPositiveButton(R$string.authorizing_option_allow, (DialogInterface.OnClickListener) new nje(function0, 3));
        cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.base_statement_refuse, (DialogInterface.OnClickListener) new xx5(function02, 2));
        aVar.g(new yx5(function02, 1));
        aVar.f(false);
        aVar.e(false);
        aVar.i(i);
        er4 k = aVar.a();
        k.k();
        b = k;
        ((ArrayMap) lazy.getValue()).put(scene, Integer.valueOf(num.intValue() + 1));
    }
}
