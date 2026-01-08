package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.eg2;
import com.oplus.aiunit.vision.fh0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CameraAlbum.kt */
@SourceDebugExtension({"SMAP\nCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/local/set/CameraAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends r {

    /* compiled from: CameraAlbum.kt */
    @SourceDebugExtension({"SMAP\nCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/local/set/CameraAlbum$CameraAlbumEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends r.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, List<Integer> list, String str) {
            super(i, null, str, list);
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            Intrinsics.checkNotNullParameter(str, "orderClause");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String[] stringArray = context.getResources().getStringArray(R$array.model_camera_folders);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            dg2.b(arrayList, stringArray);
            if (!arrayList.isEmpty()) {
                int i = this.b;
                int i2 = i & 3;
                if (i2 == 1) {
                    sb.append("(media_type = 1) AND ");
                } else if (i2 == 2) {
                    sb.append("(media_type = 3) AND ");
                } else if ((i & 256) != 0) {
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    sb.append(gvc.s(context2));
                    sb.append(" AND ");
                } else if ((i & 1024) != 0) {
                    sb.append("(media_type != 3 AND mime_type != 'image/gif') AND ");
                }
                Pattern pattern = m65.f7057a;
                sb.append("(((cshot_id = 0 ) AND bucket_id IN (");
                dg2.d(arrayList, sb, OplusEnvironment.a());
                sb.append(")) OR (_id IN (");
                sb.append(" SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)");
                sb.append(")");
                if (zt4.f13129a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                sb.append(dg2.c(null, dg2.n(arrayList)));
                sb.append("))");
                String a2 = MediaSetUtils.a(this.b, sb.toString());
                Intrinsics.checkNotNull(a2);
                return a2;
            }
            throw new IllegalArgumentException("camera folders is empty".toString());
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            int i = this.b;
            List<Integer> c = c();
            Intrinsics.checkNotNullExpressionValue(c, "getBucketIds(...)");
            String str = this.c;
            Intrinsics.checkNotNullExpressionValue(str, "mOrderClause");
            kda f = super.f(new a(i, c, str));
            Intrinsics.checkNotNullExpressionValue(f, "copy(...)");
            return f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, Context context, fue fue, boolean z) {
        super(i, context, fue);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.j = this.c.getResources().getString(R$string.model_camera);
        this.C = new a(this.y, eg2.b(), u(!z));
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.c();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final int K() {
        boolean z;
        r.a aVar = this.C;
        r.a aVar2 = null;
        if (!(aVar instanceof r.a)) {
            aVar = null;
        }
        if (aVar != null) {
            if (aVar.f > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                aVar2 = aVar;
            }
            if (aVar2 != null) {
                return aVar2.f;
            }
        }
        return 2;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "CameraAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -2147483649L & -68719476737L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        int i;
        boolean z2;
        r.a aVar = this.C;
        r.a aVar2 = null;
        if (!(aVar instanceof r.a)) {
            aVar = null;
        }
        if (aVar != null) {
            if (aVar.f > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                aVar2 = aVar;
            }
            if (aVar2 != null) {
                i = aVar2.f;
                return fh0.a(i, z);
            }
        }
        i = 2;
        return fh0.a(i, z);
    }
}
