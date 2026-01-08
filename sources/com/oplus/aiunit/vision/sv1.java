package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.tv1;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sv1 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tv1 f10092a;

    public /* synthetic */ sv1(tv1 tv1) {
        this.f10092a = tv1;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        int i;
        boolean z;
        po1<BaseDiffUpdateEventCallback> po1;
        po1<BaseDiffUpdateEventCallback> po12;
        List<AlbumViewData> list;
        Object obj2;
        boolean z2;
        boolean z3;
        String str;
        Integer num2;
        boolean z4;
        boolean z5;
        po1<BaseDiffUpdateEventCallback> po13;
        x2n x2n = (x2n) obj;
        tv1 tv1 = this.f10092a;
        Intrinsics.checkNotNullParameter(tv1, "this$0");
        MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter = tv1.g;
        if (multiTypeListAdapter != null) {
            num = Integer.valueOf(multiTypeListAdapter.L());
        } else {
            num = null;
        }
        boolean z6 = false;
        if (x2n != null) {
            i = x2n.f11948a;
        } else {
            i = 0;
        }
        kg8.c(tv1.e(), 3, new tv1.g(num, i, x2n, tv1));
        if (!(i == 0 && num != null && num.intValue() == 0)) {
            if (i == 0 || num == null || num.intValue() != i) {
                MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter2 = tv1.g;
                if (multiTypeListAdapter2 != null) {
                    multiTypeListAdapter2.T(i);
                }
                if (x2n != null) {
                    po13 = x2n.c;
                } else {
                    po13 = null;
                }
                z = h19.i(po13);
                tv1.j(i);
            } else {
                z = false;
            }
            if (!(x2n == null || (list = x2n.b) == null)) {
                MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter3 = tv1.g;
                if (multiTypeListAdapter3 != null) {
                    multiTypeListAdapter3.R(list, h19.i(x2n.c));
                }
                List<AlbumViewData> list2 = list;
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    AlbumViewData albumViewData = (AlbumViewData) obj2;
                    if (albumViewData == null || albumViewData.getAlbumId() != pr4.a()) {
                        z5 = false;
                        continue;
                    } else {
                        z5 = true;
                        continue;
                    }
                    if (z5) {
                        break;
                    }
                }
                if (obj2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Function1<Boolean, Unit> function1 = tv1.b.c;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z2));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i2 = 0;
                for (Object obj3 : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    AlbumViewData albumViewData2 = (AlbumViewData) obj3;
                    if (albumViewData2 != null) {
                        str = albumViewData2.getId();
                    } else {
                        str = null;
                    }
                    fue b = fue.b(str);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    wmc h = j45.h(b);
                    String valueOf = String.valueOf(i3);
                    if (albumViewData2 != null) {
                        num2 = Integer.valueOf(albumViewData2.getAlbumId());
                    } else {
                        num2 = null;
                    }
                    int a2 = pr4.a();
                    if (num2 != null && num2.intValue() == a2) {
                        linkedHashMap.put(valueOf, "1");
                    } else {
                        int c = pr4.c();
                        if (num2 != null && num2.intValue() == c) {
                            linkedHashMap.put(valueOf, "2");
                        } else {
                            int b2 = pr4.b();
                            if (num2 != null && num2.intValue() == b2) {
                                linkedHashMap.put(valueOf, "3");
                            } else {
                                int u = pr4.u();
                                if (num2 != null && num2.intValue() == u) {
                                    linkedHashMap.put(valueOf, "4");
                                } else {
                                    int f = pr4.f();
                                    if (num2 != null && num2.intValue() == f) {
                                        linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_QQ_0);
                                    } else {
                                        int s = pr4.s();
                                        if (num2 != null && num2.intValue() == s) {
                                            linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_QQ_1);
                                        } else {
                                            int k = pr4.k();
                                            if (num2 != null && num2.intValue() == k) {
                                                linkedHashMap.put(valueOf, "8");
                                            } else {
                                                int n = pr4.n();
                                                if (num2 != null && num2.intValue() == n) {
                                                    linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_DD);
                                                } else {
                                                    int o = pr4.o();
                                                    if (num2 != null && num2.intValue() == o) {
                                                        linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_WHATSAPP);
                                                    } else {
                                                        int p = pr4.p();
                                                        if (num2 != null && num2.intValue() == p) {
                                                            linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_MESSENGER_2);
                                                        } else {
                                                            int g = pr4.g();
                                                            if (num2 != null && num2.intValue() == g) {
                                                                linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_MESSENGER_1);
                                                            } else {
                                                                int q = pr4.q();
                                                                if (num2 != null && num2.intValue() == q) {
                                                                    linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_MESSENGER_0);
                                                                } else {
                                                                    int j = pr4.j();
                                                                    if (num2 != null && num2.intValue() == j) {
                                                                        linkedHashMap.put(valueOf, "14");
                                                                    } else {
                                                                        int x = pr4.x();
                                                                        if (num2 != null && num2.intValue() == x) {
                                                                            linkedHashMap.put(valueOf, TrackHelper.VALUE_SOURCE_IS_IM);
                                                                        } else {
                                                                            int r = pr4.r();
                                                                            if (num2 != null && num2.intValue() == r) {
                                                                                linkedHashMap.put(valueOf, "16");
                                                                            } else {
                                                                                int m = pr4.m();
                                                                                if (num2 != null && num2.intValue() == m) {
                                                                                    linkedHashMap.put(valueOf, "17");
                                                                                } else {
                                                                                    int l = pr4.l();
                                                                                    if (num2 != null && num2.intValue() == l) {
                                                                                        linkedHashMap.put(valueOf, "18");
                                                                                    } else {
                                                                                        if (h == null || !h.U()) {
                                                                                            z4 = false;
                                                                                        } else {
                                                                                            z4 = true;
                                                                                        }
                                                                                        if (z4) {
                                                                                            linkedHashMap.put(valueOf, "7");
                                                                                        } else {
                                                                                            linkedHashMap.put(valueOf, "");
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i2 = i3;
                }
                kg8.c(tv1.e(), 3, new aw1(linkedHashMap));
                String h2 = ydb.h(linkedHashMap);
                Intrinsics.checkNotNullExpressionValue(h2, "toJson(...)");
                Intrinsics.checkNotNullParameter(h2, "typeCnt");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (System.currentTimeMillis() - r8j.e(context, null, "pref_last_user_action_sort_key", 0) <= 604800000) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    ynm.c(kom.b, "2006002028", "2006002", null, false, new hn0(h2), 12);
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    r8j.k(context2, null, "pref_last_user_action_sort_key", System.currentTimeMillis());
                }
            }
            if (z) {
                MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter4 = tv1.g;
                if (multiTypeListAdapter4 != null) {
                    multiTypeListAdapter4.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (!(x2n == null || (po12 = x2n.c) == null || h19.i(po12))) {
                z6 = true;
            }
            tv1.l = z6;
            if (!(x2n == null || (po1 = x2n.c) == null)) {
                po1.b((mj5) tv1.i.getValue());
            }
        }
    }
}
