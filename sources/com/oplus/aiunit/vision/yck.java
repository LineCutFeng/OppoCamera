package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumIntentExt.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumIntentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumIntentExt.kt\ncom/oplus/gallery/sharedalbumpage/ext/SharedAlbumIntentExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes10.dex */
public final class yck {

    /* compiled from: SharedAlbumIntentExt.kt */
    @SourceDebugExtension({"SMAP\nSharedAlbumIntentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumIntentExt.kt\ncom/oplus/gallery/sharedalbumpage/ext/SharedAlbumIntentExtKt$showSelectPicturePage$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,153:1\n13309#2,2:154\n*S KotlinDebug\n*F\n+ 1 SharedAlbumIntentExt.kt\ncom/oplus/gallery/sharedalbumpage/ext/SharedAlbumIntentExtKt$showSelectPicturePage$1\n*L\n95#1:154,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function1<ArrayList<String>, Unit> $callback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.ArrayList<java.lang.String>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super ArrayList<String>, Unit> function1) {
            super(2);
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            ArrayList<String> arrayList;
            Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            if (!Intrinsics.areEqual(str, "result_success") || map == null) {
                kg8.e("SharedAlbumIntentExt", "showSelectPicturePage result is null or not success", null);
                this.$callback.invoke(new ArrayList<>());
            } else if (map.containsKey("result_path_list")) {
                Object obj = map.get("result_path_list");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
                String[] stringArray = ((Bundle) obj).getStringArray("result_data_list");
                if (stringArray != null) {
                    arrayList = new ArrayList<>();
                    for (String str2 : stringArray) {
                        arrayList.add(str2);
                    }
                } else {
                    arrayList = new ArrayList<>();
                }
                ra3.b(arrayList, new StringBuilder("showSelectPicturePage containsKey paths "), "SharedAlbumIntentExt", null);
                this.$callback.invoke(arrayList);
            } else {
                kg8.e("SharedAlbumIntentExt", "showSelectPicturePage not containsKey", null);
                this.$callback.invoke(new ArrayList<>());
            }
        }
    }

    public static final void a(BaseFragment baseFragment, SharedAlbumResponse sharedAlbumResponse, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(baseFragment, "<this>");
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        Intrinsics.checkNotNullParameter(arrayList, "selectedPaths");
        Bundle bundle = new Bundle();
        bundle.putSerializable("bundle_current_album", sharedAlbumResponse.clone());
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("bundle_shared_album_selected_path", arrayList);
        }
        b(baseFragment, "router://shared_album/timeline_fragment", bundle);
    }

    public static final void b(BaseFragment baseFragment, String str, Bundle bundle) {
        BaseFragment.D2(baseFragment, 1, 0, new pkh(str), null, null, bundle, BaseFragment.B, 26);
    }

    public static final void c(BaseFragment baseFragment, SharedAlbumResponse sharedAlbumResponse, int i) {
        Intrinsics.checkNotNullParameter(baseFragment, "<this>");
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
        Bundle bundle = new Bundle();
        bundle.putSerializable("bundle_current_album", sharedAlbumResponse);
        bundle.putInt("bundle_member_tab", i);
        b(baseFragment, "router://shared_album/member_tab_fragment", bundle);
    }

    public static final void d(Activity activity, int i, Function1<? super ArrayList<String>, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
        if (sharedAlbumConfigResponse == null) {
            sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
            ack.f1866a = sharedAlbumConfigResponse;
        }
        int i2 = R$string.base_select_max_count_limit_toast;
        int min = Math.min(sharedAlbumConfigResponse.getMaxUploadCount(), sharedAlbumConfigResponse.getMaxAlbumMediaItemCount() - i);
        if (min < sharedAlbumConfigResponse.getMaxUploadCount()) {
            i2 = com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_maximum_count_cannot_select;
        }
        bfk bfk = new bfk();
        Intrinsics.checkNotNullParameter(activity, "activity");
        bfk.d = new WeakReference<>(activity);
        bfk.e = min;
        bfk.f = sharedAlbumConfigResponse.getMaxUploadSizeMB() * 1048576;
        bfk.g = i2;
        jxc.f(38, bfk.a(), new a(function1), 8);
    }
}
