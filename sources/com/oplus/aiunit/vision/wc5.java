package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: DeleteProtectHelper.kt */
@SourceDebugExtension({"SMAP\nDeleteProtectHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteProtectHelper.kt\ncom/oplus/gallery/openabilitypage/DeleteProtectHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,125:1\n29#2:126\n81#3:127\n*S KotlinDebug\n*F\n+ 1 DeleteProtectHelper.kt\ncom/oplus/gallery/openabilitypage/DeleteProtectHelper\n*L\n115#1:126\n115#1:127\n*E\n"})
/* loaded from: classes9.dex */
public final class wc5 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11640a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: DeleteProtectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends String>> {
        public static final a INSTANCE = new a();

        /* compiled from: DeleteProtectHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.wc5$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0530a extends Lambda implements Function0<String> {
            final /* synthetic */ List<String> $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0530a(List<String> list) {
                super(0);
                this.$it = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "protectedDirs: " + this.$it;
            }
        }

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            List<? extends String> list;
            po3.f8587a.getClass();
            Object b = po3.b("delete_protect", "protected_dirs", "", "group_public");
            if (b instanceof String) {
                CharSequence charSequence = (CharSequence) b;
                if (!TextUtils.isEmpty(charSequence)) {
                    list = StringsKt.G(charSequence, new String[]{EventType.EventAssociationExtra.JOINT});
                    kg8.c("DeleteProtectHelper", 3, new C0530a(list));
                    return list;
                }
            }
            list = StringsKt.G("DCIM/:Pictures/:Download/:Movies/", new String[]{EventType.EventAssociationExtra.JOINT});
            kg8.c("DeleteProtectHelper", 3, new C0530a(list));
            return list;
        }
    }

    /* compiled from: DeleteProtectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<List<? extends String>> {
        public static final b INSTANCE = new b();

        /* compiled from: DeleteProtectHelper.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<String> $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(0);
                this.$it = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "trustedPackageNames: " + this.$it;
            }
        }

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            List<? extends String> list;
            po3.f8587a.getClass();
            Object b = po3.b("delete_protect", "trusted_package_names", "", "group_public");
            if (b instanceof String) {
                CharSequence charSequence = (CharSequence) b;
                if (!TextUtils.isEmpty(charSequence)) {
                    list = StringsKt.G(charSequence, new String[]{EventType.EventAssociationExtra.JOINT});
                    kg8.c("DeleteProtectHelper", 3, new a(list));
                    return list;
                }
            }
            list = StringsKt.G("com.coloros.phonemanager:com.coloros.gallery3d:com.oplus.encryption:com.oplus.camera:com.oppo.daydreamvideo", new String[]{EventType.EventAssociationExtra.JOINT});
            kg8.c("DeleteProtectHelper", 3, new a(list));
            return list;
        }
    }
}
