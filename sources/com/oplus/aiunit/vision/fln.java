package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ViewAction.kt */
@SourceDebugExtension({"SMAP\nViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/ViewAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,310:1\n1#2:311\n32#3,2:312\n*S KotlinDebug\n*F\n+ 1 ViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/ViewAction\n*L\n275#1:312,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class fln {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f4198a;

    /* compiled from: ViewAction.kt */
    @VisibleForTesting(otherwise = 4)
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final wmc f4199a;
        public final String b;

        public a(wmc wmc, String str) {
            Intrinsics.checkNotNullParameter(str, "mediaSetPath");
            this.f4199a = wmc;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4199a, aVar.f4199a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            wmc wmc = this.f4199a;
            if (wmc == null) {
                i = 0;
            } else {
                i = wmc.hashCode();
            }
            return this.b.hashCode() + (i * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaSetAndPath(mediaSet=");
            sb.append(this.f4199a);
            sb.append(", mediaSetPath=");
            return q15.a(sb, this.b, ')');
        }
    }

    public fln(BasePermissionsActivity basePermissionsActivity, l6b l6b) {
        Intrinsics.checkNotNullParameter(basePermissionsActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        this.f4198a = basePermissionsActivity;
        e(l6b);
        eln eln = new eln(this);
        Intrinsics.checkNotNullParameter(eln, Constants.METHOD_CALLBACK);
        l6b.f = eln;
    }

    public static ArrayList g(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            ContentValues contentValues = new ContentValues();
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj2 = jSONObject.get(next);
                if (obj2 instanceof Integer) {
                    contentValues.put(next, (Integer) obj2);
                } else if (obj2 instanceof Long) {
                    contentValues.put(next, (Long) obj2);
                } else if (obj2 instanceof Double) {
                    contentValues.put(next, (Double) obj2);
                } else if (obj2 instanceof Boolean) {
                    contentValues.put(next, (Boolean) obj2);
                } else {
                    contentValues.put(next, obj2.toString());
                }
            }
            arrayList.add(contentValues);
        }
        return arrayList;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r3v0 com.oplus.aiunit.vision.fue), (wrap: char : ?: SGET   org.apache.commons.io.IOUtils.DIR_SEPARATOR_UNIX char), (wrap: long : 0x0012: INVOKE  (r1v0 long A[REMOVE]) =  type: STATIC call: java.lang.System.currentTimeMillis():long)] */
    @VisibleForTesting
    public static a h(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(fue);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(System.currentTimeMillis());
        String sb2 = sb.toString();
        fue b = fue.b(sb2);
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        return new a(j45.h(b), sb2);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x00f4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0253 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0124 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v36, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v40, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0124, code lost:
        if (r3 == null) goto L_0x0128;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0274  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0279  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.fue a(android.content.Intent r13) {
        /*
        // Method dump skipped, instructions count: 664
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fln.a(android.content.Intent):com.oplus.aiunit.vision.fue");
    }

    public abstract String b();

    public final boolean c(fue fue) {
        boolean z;
        Intrinsics.checkNotNullParameter(fue, "<this>");
        MediaObject g = j45.g(fue);
        if (!(g instanceof qlc) || (g instanceof i7n)) {
            z = false;
        } else {
            z = true;
        }
        nl.f("isLocalMediaItem, result: ", z, b(), null);
        return z;
    }

    public abstract boolean d(ka7 ka7, Intent intent);

    public abstract void e(l6b l6b);

    public final Fragment f(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "routerName");
        if3.b("startFragment, to: ", str, b(), null);
        FragmentManager supportFragmentManager = this.f4198a.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return i58.e(supportFragmentManager, null, R$id.base_fragment_container, new pkh(str), null, null, bundle, this.f4198a, true, null, 0, 793);
    }
}
