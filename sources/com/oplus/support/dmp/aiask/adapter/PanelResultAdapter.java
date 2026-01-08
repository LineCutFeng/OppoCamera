package com.oplus.support.dmp.aiask.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.c4d;
import com.oplus.aiunit.vision.ire;
import com.oplus.aiunit.vision.jre;
import com.oplus.aiunit.vision.kre;
import com.oplus.aiunit.vision.lre;
import com.oplus.aiunit.vision.m4d;
import com.oplus.aiunit.vision.mre;
import com.oplus.aiunit.vision.nre;
import com.oplus.aiunit.vision.ore;
import com.oplus.aiunit.vision.u5m;
import com.oplus.aiunit.vision.wr4;
import com.oplus.aiunit.vision.x67;
import com.oplus.aiunit.vision.y1c;
import com.oplus.aiunit.vision.z63;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.aiask.data.CalendarReference;
import com.oplus.dmp.sdk.aiask.data.FileReference;
import com.oplus.dmp.sdk.aiask.data.GalleryReference;
import com.oplus.dmp.sdk.aiask.data.MemoryReference;
import com.oplus.dmp.sdk.aiask.data.NoteReference;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.data.SettingsReference;
import com.oplus.dmp.sdk.aiask.data.ThirdFileReference;
import com.oplus.dmp.sdk.aiask.data.TodoReference;
import com.oplus.support.dmp.aiask.R$drawable;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.R$layout;
import com.oplus.support.dmp.aiask.R$string;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PanelResultAdapter.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/PanelResultAdapter;", "Lcom/oplus/support/dmp/aiask/adapter/SectionedRecyclerViewAdapter;", "Lcom/oplus/support/dmp/aiask/adapter/HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPanelResultAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PanelResultAdapter.kt\ncom/oplus/support/dmp/aiask/adapter/PanelResultAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,394:1\n215#2:395\n216#2:403\n215#2:425\n216#2:433\n215#2:434\n216#2:442\n215#2:457\n216#2:465\n215#2:466\n216#2:474\n372#3,7:396\n372#3,7:404\n372#3,7:411\n372#3,7:418\n372#3,7:426\n372#3,7:435\n372#3,7:443\n372#3,7:450\n372#3,7:458\n372#3,7:467\n37#4,2:475\n37#4,2:477\n37#4,2:479\n*S KotlinDebug\n*F\n+ 1 PanelResultAdapter.kt\ncom/oplus/support/dmp/aiask/adapter/PanelResultAdapter\n*L\n55#1:395\n55#1:403\n69#1:425\n69#1:433\n75#1:434\n75#1:442\n85#1:457\n85#1:465\n90#1:466\n90#1:474\n56#1:396,7\n62#1:404,7\n66#1:411,7\n67#1:418,7\n70#1:426,7\n76#1:435,7\n80#1:443,7\n84#1:450,7\n86#1:458,7\n91#1:467,7\n144#1:475,2\n200#1:477,2\n380#1:479,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PanelResultAdapter extends SectionedRecyclerViewAdapter<HeaderViewHolder, RecyclerView.ViewHolder, RecyclerView.ViewHolder> {
    public final AIAskViewModel f;
    public SparseArray<Map<String, List<Reference>>> g;
    public final boolean h;
    public LinkedHashMap<String, List<Reference>> i = new LinkedHashMap<>();
    public boolean j;
    public RecyclerView k;
    public boolean l;

    public PanelResultAdapter(AIAskViewModel aIAskViewModel, SparseArray<Map<String, List<Reference>>> sparseArray, boolean z) {
        Intrinsics.checkNotNullParameter(aIAskViewModel, "mViewModel");
        Intrinsics.checkNotNullParameter(sparseArray, "allItems");
        this.f = aIAskViewModel;
        this.g = sparseArray;
        this.h = z;
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final int A() {
        return this.i.size();
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final int B(int i) {
        boolean z;
        boolean z2;
        if (i >= this.i.size()) {
            return -4;
        }
        Set<String> keySet = this.i.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        String str = ((String[]) keySet.toArray(new String[0]))[i];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        if (Intrinsics.areEqual(str, SettingsReference.class.getName())) {
            return 3;
        }
        if (Intrinsics.areEqual(str, NoteReference.class.getName())) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, TodoReference.class.getName());
        }
        if (z) {
            return 4;
        }
        if (Intrinsics.areEqual(str, MemoryReference.class.getName())) {
            return 8;
        }
        if (Intrinsics.areEqual(str, CalendarReference.class.getName())) {
            return 5;
        }
        if (Intrinsics.areEqual(str, FileReference.class.getName())) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(str, ThirdFileReference.class.getName());
        }
        if (z2) {
            return 6;
        }
        if (Intrinsics.areEqual(str, GalleryReference.class.getName())) {
            return 7;
        }
        if (Intrinsics.areEqual(str, PanelMoreViewHolder.class.getName())) {
            return 2;
        }
        if (Intrinsics.areEqual(str, PanelMoreTextViewHolder.class.getName())) {
            return 1;
        }
        if (Intrinsics.areEqual(str, PanelEmptyViewHolder.class.getName())) {
            return 0;
        }
        return -4;
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final boolean D(int i) {
        if (!this.h) {
            return true;
        }
        if (i == 1 || (i == 0 && this.j)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final void E(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        Reference reference = null;
        if (viewHolder instanceof SettingViewHolder) {
            List<Reference> list = this.i.get(SettingsReference.class.getName());
            if (list != null) {
                reference = list.get(i);
            }
            Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.data.SettingsReference");
            SettingsReference settingsReference = (SettingsReference) reference;
            SettingViewHolder settingViewHolder = (SettingViewHolder) viewHolder;
            settingViewHolder.D(settingsReference);
            View view = settingViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            wr4.i(view, new ire(this, settingsReference));
        } else if (viewHolder instanceof NoteViewHolder) {
            List<Reference> list2 = this.i.get(NoteReference.class.getName());
            if (list2 != null) {
                reference = list2.get(i);
            }
            if (reference != null) {
                NoteViewHolder noteViewHolder = (NoteViewHolder) viewHolder;
                noteViewHolder.D(reference);
                View view2 = noteViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                wr4.i(view2, new jre(this, reference));
            }
        } else if (viewHolder instanceof MemoryViewHolder) {
            List<Reference> list3 = this.i.get(MemoryReference.class.getName());
            if (list3 != null) {
                reference = list3.get(i);
            }
            Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.data.MemoryReference");
            MemoryReference memoryReference = (MemoryReference) reference;
            MemoryViewHolder memoryViewHolder = (MemoryViewHolder) viewHolder;
            memoryViewHolder.D(memoryReference);
            View view3 = memoryViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            wr4.i(view3, new kre(this, memoryReference));
        } else if (viewHolder instanceof CalendarViewHolder) {
            List<Reference> list4 = this.i.get(CalendarReference.class.getName());
            if (list4 != null) {
                reference = list4.get(i);
            }
            Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.data.CalendarReference");
            CalendarReference calendarReference = (CalendarReference) reference;
            CalendarViewHolder calendarViewHolder = (CalendarViewHolder) viewHolder;
            calendarViewHolder.D(calendarReference);
            View view4 = calendarViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view4, "itemView");
            wr4.i(view4, new lre(this, calendarReference));
        } else if (viewHolder instanceof FileViewHolder) {
            List<Reference> list5 = this.i.get(FileReference.class.getName());
            if (list5 != null) {
                reference = list5.get(i);
            }
            if (reference != null) {
                FileViewHolder fileViewHolder = (FileViewHolder) viewHolder;
                fileViewHolder.D(reference);
                View view5 = fileViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view5, "itemView");
                wr4.i(view5, new mre(this, reference));
            }
        } else if (viewHolder instanceof PanelGalleryViewHolder) {
            List<Reference> list6 = this.i.get(GalleryReference.class.getName());
            if (list6 != null) {
                reference = list6.get(i);
            }
            Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.data.GalleryReference");
            GalleryReference galleryReference = (GalleryReference) reference;
            PanelGalleryViewHolder panelGalleryViewHolder = (PanelGalleryViewHolder) viewHolder;
            panelGalleryViewHolder.getClass();
            Intrinsics.checkNotNullParameter(galleryReference, MapController.ITEM_LAYER_TAG);
            Context context = GlobalContext.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            if (u5m.b == null) {
                u5m.b = new y1c<>(context);
            }
            u5m.a aVar = new u5m.a(context);
            String uri = galleryReference.getUri();
            Intrinsics.checkNotNullParameter(uri, "uri");
            aVar.c = uri;
            aVar.e = Integer.valueOf(R$drawable.ai_ask_transparent);
            aVar.f = Integer.valueOf(R$drawable.ai_ask_gallery_error);
            aVar.a(panelGalleryViewHolder.b);
            View view6 = panelGalleryViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view6, "itemView");
            wr4.i(view6, new nre(this, galleryReference));
        } else if (viewHolder instanceof PanelMoreViewHolder) {
            PanelMoreViewHolder panelMoreViewHolder = (PanelMoreViewHolder) viewHolder;
            Map<String, List<Reference>> map = this.g.get(1);
            Intrinsics.checkNotNullExpressionValue(map, "get(...)");
            Map<String, List<Reference>> map2 = map;
            panelMoreViewHolder.getClass();
            Intrinsics.checkNotNullParameter(map2, "nonPreferenceList");
            Iterator<T> it = map2.values().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                i4 += ((List) it.next()).size();
            }
            panelMoreViewHolder.b.setText(panelMoreViewHolder.f16044a.getContext().getResources().getString(R$string.ai_ask_other_related_content_number, String.valueOf(i4)));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i5 = 0;
            for (Object obj : map2.keySet()) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i5 == map2.keySet().size() - 1) {
                    if (Intrinsics.areEqual(str, FileReference.class.getName())) {
                        i3 = R$drawable.ai_ask_document_icon;
                    } else if (Intrinsics.areEqual(str, CalendarReference.class.getName())) {
                        i3 = R$drawable.ai_ask_calendar_icon;
                    } else if (Intrinsics.areEqual(str, GalleryReference.class.getName())) {
                        i3 = R$drawable.ai_ask_gallery_icon;
                    } else if (Intrinsics.areEqual(str, SettingsReference.class.getName())) {
                        i3 = R$drawable.ai_ask_setting_icon;
                    } else if (Intrinsics.areEqual(str, NoteReference.class.getName())) {
                        i3 = R$drawable.ai_ask_note_icon;
                    } else if (Intrinsics.areEqual(str, MemoryReference.class.getName())) {
                        i3 = R$drawable.ai_ask_memory_icon;
                    } else {
                        i3 = R$drawable.ai_ask_document_icon;
                    }
                } else if (Intrinsics.areEqual(str, FileReference.class.getName())) {
                    i3 = R$drawable.ai_ask_document_icon_half;
                } else if (Intrinsics.areEqual(str, CalendarReference.class.getName())) {
                    i3 = R$drawable.ai_ask_calendar_icon_half;
                } else if (Intrinsics.areEqual(str, GalleryReference.class.getName())) {
                    i3 = R$drawable.ai_ask_gallery_icon_half;
                } else if (Intrinsics.areEqual(str, SettingsReference.class.getName())) {
                    i3 = R$drawable.ai_ask_setting_icon_half;
                } else if (Intrinsics.areEqual(str, NoteReference.class.getName())) {
                    i3 = R$drawable.ai_ask_note_icon_half;
                } else if (Intrinsics.areEqual(str, MemoryReference.class.getName())) {
                    i3 = R$drawable.ai_ask_memory_icon_half;
                } else {
                    i3 = R$drawable.ai_ask_document_icon;
                }
                linkedHashSet.add(Integer.valueOf(i3));
                i5 = i6;
            }
            int c = wr4.c(16);
            int c2 = wr4.c(20);
            int c3 = wr4.c(20);
            int c4 = wr4.c(15);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : linkedHashSet) {
                if (((Number) obj2).intValue() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList2.add(ContextCompat.getDrawable(panelMoreViewHolder.itemView.getContext(), ((Number) next).intValue()));
                i7 = i8;
            }
            LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList2.toArray(new Drawable[0]));
            int i9 = 0;
            for (Object obj3 : linkedHashSet) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((Number) obj3).intValue();
                if (linkedHashSet.size() > 0) {
                    if (i9 < 0 || i9 >= linkedHashSet.size()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        if (i9 == linkedHashSet.size() - 1) {
                            i2 = c2;
                        } else {
                            i2 = c;
                        }
                        layerDrawable.setLayerSize(i9, i2, c3);
                        layerDrawable.setLayerInsetStart(i9, c4 * i9);
                        i9 = i10;
                    }
                }
                i9 = i10;
            }
            panelMoreViewHolder.c.setImageDrawable(layerDrawable);
            View view7 = panelMoreViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view7, "itemView");
            wr4.i(view7, new ore(this));
        } else if (viewHolder instanceof PanelMoreTextViewHolder) {
            PanelMoreTextViewHolder panelMoreTextViewHolder = (PanelMoreTextViewHolder) viewHolder;
            panelMoreTextViewHolder.b.setText(panelMoreTextViewHolder.f16043a.getContext().getResources().getString(R$string.ai_ask_other_related_content));
        } else if (viewHolder instanceof PanelEmptyViewHolder) {
            ((PanelEmptyViewHolder) viewHolder).getClass();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final void G(HeaderViewHolder headerViewHolder, int i) {
        String str;
        TextView textView;
        TextView textView2;
        HeaderViewHolder headerViewHolder2 = headerViewHolder;
        int B = B(i);
        if (!(this.k != null || headerViewHolder2 == null || (textView2 = headerViewHolder2.f16037a) == null)) {
            textView2.setText("");
        }
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            switch (B) {
                case 3:
                    str = recyclerView.getContext().getResources().getString(R$string.ai_ask_settings_name);
                    break;
                case 4:
                    str = recyclerView.getContext().getResources().getString(R$string.ai_ask_note_name);
                    break;
                case 5:
                    str = recyclerView.getContext().getResources().getString(R$string.ai_ask_calendar_name);
                    break;
                case 6:
                    str = recyclerView.getContext().getResources().getString(R$string.ai_ask_document_name);
                    break;
                case 7:
                    str = recyclerView.getContext().getResources().getString(R$string.ai_ask_photo_name);
                    break;
                case 8:
                    Context context = recyclerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    str = wr4.d(context);
                    break;
                default:
                    return;
            }
            if (headerViewHolder2 != null && (textView = headerViewHolder2.f16037a) != null) {
                textView.setText(str);
            }
        }
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final RecyclerView.ViewHolder H(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        AIAskViewModel aIAskViewModel = this.f;
        switch (i) {
            case 0:
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_empty, viewGroup, false);
                Intrinsics.checkNotNull(inflate);
                return new PanelEmptyViewHolder(inflate);
            case 1:
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_more_text, viewGroup, false);
                Intrinsics.checkNotNull(inflate2);
                return new PanelMoreTextViewHolder(inflate2);
            case 2:
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_more_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate3);
                return new PanelMoreViewHolder(inflate3);
            case 3:
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_setting_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate4);
                return new SettingViewHolder(inflate4, true);
            case 4:
                View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_note_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate5);
                return new NoteViewHolder(inflate5, aIAskViewModel, true);
            case 5:
                View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_calendar_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate6);
                return new CalendarViewHolder(inflate6, true);
            case 6:
                View inflate7 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_file_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate7);
                return new FileViewHolder(inflate7, aIAskViewModel, true);
            case 7:
                View inflate8 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_panel_item_result_grid, viewGroup, false);
                Intrinsics.checkNotNull(inflate8);
                return new PanelGalleryViewHolder(inflate8);
            case 8:
                View inflate9 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ai_ask_item_memory_result, viewGroup, false);
                Intrinsics.checkNotNull(inflate9);
                return new MemoryViewHolder(inflate9, aIAskViewModel, true);
            default:
                throw new IllegalArgumentException("Invalid view type");
        }
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final HeaderViewHolder J(ViewGroup viewGroup) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.ai_ask_item_title, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new HeaderViewHolder(inflate, R$id.ai_ask_panel_result_title);
    }

    public final void M(SparseArray<Map<String, List<Reference>>> sparseArray, boolean z) {
        Intrinsics.checkNotNullParameter(sparseArray, "newItems");
        LinkedHashMap<String, List<Reference>> linkedHashMap = new LinkedHashMap<>();
        if (!z) {
            Map<String, List<Reference>> map = sparseArray.get(1);
            if (map != null) {
                for (Map.Entry<String, List<Reference>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    List<Reference> value = entry.getValue();
                    List<Reference> list = linkedHashMap.get(key);
                    if (list == null) {
                        list = new ArrayList<>();
                        linkedHashMap.put(key, list);
                    }
                    list.addAll(value);
                }
            }
        } else if (this.l) {
            Map<String, List<Reference>> map2 = sparseArray.get(0);
            if (map2 != null) {
                for (Map.Entry<String, List<Reference>> entry2 : map2.entrySet()) {
                    String key2 = entry2.getKey();
                    List<Reference> value2 = entry2.getValue();
                    List<Reference> list2 = linkedHashMap.get(key2);
                    if (list2 == null) {
                        list2 = new ArrayList<>();
                        linkedHashMap.put(key2, list2);
                    }
                    list2.addAll(value2);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                this.j = false;
                Map<String, List<Reference>> map3 = sparseArray.get(1);
                Intrinsics.checkNotNullExpressionValue(map3, "get(...)");
                if (true ^ map3.isEmpty()) {
                    String name = PanelMoreViewHolder.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    List<Reference> list3 = linkedHashMap.get(name);
                    if (list3 == null) {
                        list3 = new ArrayList<>();
                        linkedHashMap.put(name, list3);
                    }
                    list3.addAll(CollectionsKt.listOf(new c4d(0)));
                }
            } else {
                this.j = true;
                String name2 = PanelEmptyViewHolder.class.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                List<Reference> list4 = linkedHashMap.get(name2);
                if (list4 == null) {
                    list4 = new ArrayList<>();
                    linkedHashMap.put(name2, list4);
                }
                list4.addAll(CollectionsKt.listOf(new x67(0)));
                String name3 = PanelMoreTextViewHolder.class.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                List<Reference> list5 = linkedHashMap.get(name3);
                if (list5 == null) {
                    list5 = new ArrayList<>();
                    linkedHashMap.put(name3, list5);
                }
                list5.addAll(CollectionsKt.listOf(new m4d(0)));
                Map<String, List<Reference>> map4 = sparseArray.get(1);
                if (map4 != null) {
                    for (Map.Entry<String, List<Reference>> entry3 : map4.entrySet()) {
                        String key3 = entry3.getKey();
                        List<Reference> value3 = entry3.getValue();
                        List<Reference> list6 = linkedHashMap.get(key3);
                        if (list6 == null) {
                            list6 = new ArrayList<>();
                            linkedHashMap.put(key3, list6);
                        }
                        list6.addAll(value3);
                    }
                }
            }
        } else {
            Map<String, List<Reference>> map5 = sparseArray.get(0);
            if (map5 != null) {
                for (Map.Entry<String, List<Reference>> entry4 : map5.entrySet()) {
                    String key4 = entry4.getKey();
                    List<Reference> value4 = entry4.getValue();
                    List<Reference> list7 = linkedHashMap.get(key4);
                    if (list7 == null) {
                        list7 = new ArrayList<>();
                        linkedHashMap.put(key4, list7);
                    }
                    list7.addAll(value4);
                }
            }
            if (linkedHashMap.isEmpty()) {
                this.j = true;
                String name4 = PanelEmptyViewHolder.class.getName();
                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                List<Reference> list8 = linkedHashMap.get(name4);
                if (list8 == null) {
                    list8 = new ArrayList<>();
                    linkedHashMap.put(name4, list8);
                }
                list8.addAll(CollectionsKt.listOf(new x67(0)));
            } else {
                this.j = false;
            }
            String name5 = PanelMoreTextViewHolder.class.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            List<Reference> list9 = linkedHashMap.get(name5);
            if (list9 == null) {
                list9 = new ArrayList<>();
                linkedHashMap.put(name5, list9);
            }
            list9.addAll(CollectionsKt.listOf(new m4d(0)));
            Map<String, List<Reference>> map6 = sparseArray.get(1);
            if (map6 != null) {
                for (Map.Entry<String, List<Reference>> entry5 : map6.entrySet()) {
                    String key5 = entry5.getKey();
                    List<Reference> value5 = entry5.getValue();
                    List<Reference> list10 = linkedHashMap.get(key5);
                    if (list10 == null) {
                        list10 = new ArrayList<>();
                        linkedHashMap.put(key5, list10);
                    }
                    list10.addAll(value5);
                }
            }
        }
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(this, linkedHashMap, z) { // from class: com.oplus.support.dmp.aiask.adapter.PanelResultAdapter$updateData$diffResult$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PanelResultAdapter f16046a;
            public final /* synthetic */ LinkedHashMap<String, List<Reference>> b;
            public final /* synthetic */ boolean c;

            {
                this.f16046a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Collection<List<Reference>> values = this.f16046a.i.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                List flatten = CollectionsKt.flatten(values);
                Collection<List<Reference>> values2 = this.b.values();
                Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
                List flatten2 = CollectionsKt.flatten(values2);
                if (i >= flatten.size() || i2 >= flatten2.size()) {
                    return false;
                }
                return Intrinsics.areEqual(flatten.get(i), flatten2.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Collection<List<Reference>> values = this.f16046a.i.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                List flatten = CollectionsKt.flatten(values);
                Collection<List<Reference>> values2 = this.b.values();
                Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
                List flatten2 = CollectionsKt.flatten(values2);
                if (i >= flatten.size() || i2 >= flatten2.size() || ((Reference) flatten.get(i)).getDocID() != ((Reference) flatten2.get(i2)).getDocID()) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                int i;
                LinkedHashMap<String, List<Reference>> linkedHashMap2 = this.b;
                int size = linkedHashMap2.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int i4 = 1;
                    boolean z2 = this.c;
                    PanelResultAdapter panelResultAdapter = this.f16046a;
                    if (z2 && (i3 == 1 || (i3 == 0 && panelResultAdapter.j))) {
                        i4 = 0;
                    }
                    panelResultAdapter.getClass();
                    List<Reference> list11 = panelResultAdapter.i.get(((String[]) linkedHashMap2.keySet().toArray(new String[0]))[i3]);
                    if (list11 != null) {
                        i = list11.size();
                    } else {
                        i = 0;
                    }
                    i2 += i4 + i;
                }
                return i2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                PanelResultAdapter panelResultAdapter = this.f16046a;
                int A = panelResultAdapter.A();
                int i = 0;
                for (int i2 = 0; i2 < A; i2++) {
                    i += panelResultAdapter.z(i2) + (panelResultAdapter.D(i2) ? 1 : 0) + 0;
                }
                return i;
            }
        });
        Intrinsics.checkNotNullExpressionValue(calculateDiff, "calculateDiff(...)");
        this.i = linkedHashMap;
        this.g = sparseArray;
        calculateDiff.dispatchUpdatesTo(this);
        L();
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.k = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this, layoutManager) { // from class: com.oplus.support.dmp.aiask.adapter.PanelResultAdapter$onAttachedToRecyclerView$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ PanelResultAdapter f16045a;
                public final /* synthetic */ RecyclerView.LayoutManager b;

                {
                    this.f16045a = r1;
                    this.b = r2;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.f16045a.getItemViewType(i) == 7) {
                        return 1;
                    }
                    return ((GridLayoutManager) this.b).getSpanCount();
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.k = null;
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final int z(int i) {
        List<Reference> list = this.i.get(((String[]) this.i.keySet().toArray(new String[0]))[i]);
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final void C() {
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final void F() {
    }

    @Override // com.oplus.support.dmp.aiask.adapter.SectionedRecyclerViewAdapter
    public final void I() {
    }
}
