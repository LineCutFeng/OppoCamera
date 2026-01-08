package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IAvAssetMetadata.kt */
/* loaded from: classes9.dex */
public interface z3a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f12827a = a.f12828a;

    /* compiled from: IAvAssetMetadata.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ a f12828a = new a();
        public static final Lazy<Set<String>> b = LazyKt.lazy(C0592a.INSTANCE);

        /* compiled from: IAvAssetMetadata.kt */
        /* renamed from: com.oplus.aiunit.vision.z3a$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0592a extends Lambda implements Function0<Set<? extends String>> {
            public static final C0592a INSTANCE = new C0592a();

            public C0592a() {
                super(0);
            }

            /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Set<? extends String> invoke() {
                return SetsKt.setOf((Object[]) new String[]{"ultra.hdr.info", "local.hdr.meta.data"});
            }
        }

        public static Set a() {
            return b.getValue();
        }
    }

    ExtendStruct<?> a(MetadataType metadataType, String str);

    void b();

    Object c(MetadataType metadataType, String str);

    Map<String, Object> d(Map<MetadataType, ? extends List<String>> map);

    void e(MetadataType metadataType, String str, Object obj);
}
