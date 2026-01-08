package com.oplus.aiunit.travelalbum.slot;

import android.util.Log;
import com.google.gson.Gson;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.travelalbum.data.TravelAlbumConstant;
import com.oplus.aiunit.travelalbum.request.TravelAlbumRequest;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TravelAlbumInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final void a(String str) {
        Log.d("TravelAlbumInputSlot", "[putParam] AI SDK, paramName: travel_album_param_name param: " + str);
        setCustomParam(TravelAlbumConstant.PARAM_ACTION_NAME, str);
    }

    public final void cluster(TravelAlbumRequest travelAlbumRequest) {
        Intrinsics.checkNotNullParameter(travelAlbumRequest, SearchProtocol.ARG_REQUEST);
        a(TravelAlbumConstant.ACTION_TRAVEL_ALBUM_SCORE);
        setCustomParam("packageJson", new Gson().toJson(travelAlbumRequest));
    }

    public final void getVersionName() {
        a(TravelAlbumConstant.ACTION_TRAVEL_ALBUM_VERSION);
    }
}
