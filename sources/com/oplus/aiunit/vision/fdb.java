package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingCodec.kt */
@SourceDebugExtension({"SMAP\nOperatingCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingCodec.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/JsonCodec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n2634#2:136\n1#3:137\n1#3:138\n*S KotlinDebug\n*F\n+ 1 OperatingCodec.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/JsonCodec\n*L\n61#1:136\n61#1:137\n*E\n"})
/* loaded from: classes10.dex */
public final class fdb {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4087a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OperatingCodec.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Gson> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new GsonBuilder().registerTypeAdapter(yde.class, new JsonOperatingAdapter()).excludeFieldsWithoutExposeAnnotation().create();
        }
    }
}
