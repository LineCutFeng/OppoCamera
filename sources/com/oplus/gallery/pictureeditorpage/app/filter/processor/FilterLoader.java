package com.oplus.gallery.pictureeditorpage.app.filter.processor;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cea;
import com.oplus.aiunit.vision.fd8;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* loaded from: classes10.dex */
public final class FilterLoader implements na1.b<List<Object>> {
    public static final Object e = new Object();
    public static final List<Filter> f = CollectionsKt.listOf((Object[]) new Filter[0]);

    /* renamed from: a  reason: collision with root package name */
    public final Resources f15267a;
    public final Bitmap b;
    public final ArrayList<Filter> c = new ArrayList<>();
    public final HashMap<String, Filter> d = new HashMap<>();

    /* loaded from: classes10.dex */
    public enum Filter {
        F_ORIGINAL("gallery_original", 0.0f, 1.0f, 0.5f, R$id.picture3d_editor_id_filter_original, R$string.picture3d_editor_text_filter_original);
        
        final int mFilterId;
        final String mFilterIdentifier;
        final int mFilterText;
        final float mMaxValue;
        final float mMiddleValue;
        final float mMinValue;

        Filter(String str, float f, float f2, float f3, int i, int i2) {
            this.mFilterIdentifier = str;
            this.mMinValue = f;
            this.mMaxValue = f2;
            this.mMiddleValue = f3;
            this.mFilterId = i;
            this.mFilterText = i2;
        }

        public static List<Integer> getFilterIdArray() {
            ArrayList arrayList;
            synchronized (FilterLoader.e) {
                arrayList = new ArrayList();
                Filter[] values = values();
                for (Filter filter : values) {
                    if (FilterLoader.c(filter)) {
                        arrayList.add(Integer.valueOf(filter.mFilterId));
                    }
                }
            }
            return arrayList;
        }

        public static List<Integer> getFilterTextArray() {
            ArrayList arrayList;
            synchronized (FilterLoader.e) {
                arrayList = new ArrayList();
                Filter[] values = values();
                for (Filter filter : values) {
                    if (FilterLoader.c(filter)) {
                        arrayList.add(Integer.valueOf(filter.mFilterText));
                    }
                }
            }
            return arrayList;
        }
    }

    public FilterLoader(Resources resources, Bitmap bitmap) {
        this.f15267a = resources;
        this.b = bitmap;
        synchronized (e) {
            Filter[] values = Filter.values();
            for (Filter filter : values) {
                if (c(filter)) {
                    this.d.put(filter.mFilterIdentifier, filter);
                    this.c.add(filter);
                }
            }
        }
    }

    public static boolean c(Filter filter) {
        if (f.contains(filter)) {
            Map<String, cea> map = fd8.f4086a;
            if (!fd8.b("pref_jiangwen_filter_enable")) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        Bitmap bitmap;
        if (this.f15267a == null || (bitmap = this.b) == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return false;
        }
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final /* bridge */ /* synthetic */ List<Object> b(na1.d dVar) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }
}
