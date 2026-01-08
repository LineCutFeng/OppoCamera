package com.oplus.aiunit.vision;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;
import com.videoeditor.requestconverter.utils.TimeUtil;

/* compiled from: JsonUtil.java */
/* loaded from: classes12.dex */
public final class aeb {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1896a = e93.b("JsonUtil");
    public static final Gson b;

    /* compiled from: JsonUtil.java */
    /* loaded from: classes12.dex */
    public class a implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            Expose expose = (Expose) fieldAttributes.getAnnotation(Expose.class);
            if (expose == null || expose.deserialize()) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: JsonUtil.java */
    /* loaded from: classes12.dex */
    public class b implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            Expose expose = (Expose) fieldAttributes.getAnnotation(Expose.class);
            if (expose == null || expose.serialize()) {
                return false;
            }
            return true;
        }
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setDateFormat(TimeUtil.FULL_FORMAT);
        gsonBuilder.serializeSpecialFloatingPointValues();
        gsonBuilder.addSerializationExclusionStrategy(new b()).addDeserializationExclusionStrategy(new a());
        b = gsonBuilder.create();
    }

    public static String a(Object obj) {
        try {
            return b.toJson(obj);
        } catch (Exception e) {
            cj0.f(f1896a, mz4.b(e, new StringBuilder("[toJson]: ")), null);
            return "";
        }
    }
}
