package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.lf5;
import com.oplus.aiunit.vision.sf5;
import com.oplus.aiunit.vision.vjc;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: DetailsDialogHelper.java */
/* loaded from: classes8.dex */
public final class rf5 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f9442a;
    public sf5.a b;
    public a d;
    public PanelDialog e;
    public final vjc f;
    public LinearLayout g;
    public View h;
    public View i;
    public COUIToolbar j;
    public final kmn k = new kmn();
    public final Handler c = new Handler(Looper.getMainLooper());

    /* compiled from: DetailsDialogHelper.java */
    /* loaded from: classes8.dex */
    public class a extends BaseAdapter implements lf5.c {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<String> f9443a;
        public int b;

        public a(vjc vjc) {
            String str;
            String str2;
            String str3;
            this.f9443a = new ArrayList<>(vjc.f11296a.size());
            this.b = -1;
            Iterator<Map.Entry<Integer, Object>> it = vjc.iterator();
            while (it.hasNext()) {
                Map.Entry<Integer, Object> next = it.next();
                boolean z = true;
                if (next.getKey().intValue() != 1) {
                    int intValue = next.getKey().intValue();
                    ArrayList<String> arrayList = this.f9443a;
                    rf5 rf5 = rf5.this;
                    String str4 = null;
                    BaseActivity baseActivity = rf5.this.f9442a;
                    if (intValue == 4) {
                        this.b = arrayList.size();
                        sf5.b(rf5.f9442a, (double[]) next.getValue(), this);
                    } else if (intValue == 100) {
                        String obj = next.getValue().toString();
                        rf5.getClass();
                        str4 = OplusEnvironment.t(obj, bq4.d("is_tablet", false, false));
                    } else if (intValue != 108) {
                        switch (intValue) {
                            case 10:
                                StringBuilder b = zm7.b((String) next.getValue(), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                                b.append(baseActivity.getString(R$string.base_details_pixel_unit));
                                str4 = b.toString();
                                break;
                            case 11:
                                String string = baseActivity.getString(R$string.base_details_fps_format_info);
                                Object[] objArr = new Object[1];
                                rf5.getClass();
                                double parseDouble = Double.parseDouble((String) next.getValue());
                                int i = (int) parseDouble;
                                if (parseDouble == ((double) i)) {
                                    str2 = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i));
                                } else {
                                    str2 = String.format("%.2f", Double.valueOf(parseDouble)).replaceAll("\\.?0+$", "");
                                }
                                objArr[0] = str2;
                                str4 = String.format(string, objArr);
                                break;
                            case 12:
                                str4 = com.oplus.gallery.standard_lib.file.utils.a.A(((Long) next.getValue()).longValue(), baseActivity);
                                break;
                            default:
                                switch (intValue) {
                                    case 103:
                                        str4 = b.e((String) next.getValue(), "f");
                                        break;
                                    case 104:
                                        str4 = b.i((String) next.getValue(), false);
                                        break;
                                    case 105:
                                        if (!((((vjc.a) next.getValue()).f11297a & 1) == 0 ? false : z)) {
                                            str4 = baseActivity.getString(R$string.base_details_flash_off);
                                            break;
                                        } else {
                                            str4 = baseActivity.getString(R$string.base_details_flash_on);
                                            break;
                                        }
                                    case 106:
                                        if (next.getValue() != null) {
                                            str3 = next.getValue().toString();
                                        } else {
                                            str3 = "0";
                                        }
                                        if (!"1".equals(str3)) {
                                            str4 = baseActivity.getString(R$string.base_details_auto);
                                            break;
                                        } else {
                                            str4 = baseActivity.getString(R$string.base_details_manual);
                                            break;
                                        }
                                    default:
                                        Object value = next.getValue();
                                        if (value == null) {
                                            kg8.K("%s's value is Null", sf5.a(next.getKey().intValue(), baseActivity), null);
                                            break;
                                        } else {
                                            str4 = value.toString();
                                            break;
                                        }
                                }
                        }
                    } else {
                        str4 = b.d((String) next.getValue());
                    }
                    int intValue2 = next.getKey().intValue();
                    HashMap<Integer, Integer> hashMap = vjc.b;
                    if (hashMap.containsKey(Integer.valueOf(intValue2))) {
                        str = String.format("%s :%s %s", sf5.a(intValue2, baseActivity), str4, baseActivity.getString(hashMap.get(Integer.valueOf(intValue2)).intValue()));
                    } else {
                        str = String.format("%s :%s", sf5.a(intValue2, baseActivity), str4);
                    }
                    if (next.getKey().intValue() != 4) {
                        arrayList.add(str);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.lf5.c
        public final void a(String str, eq4 eq4) {
            if (str != null && str.trim().length() > 0) {
                rf5.this.c.post(new aae(1, this, str));
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            return false;
        }

        public final void b() {
            rf5 rf5 = rf5.this;
            rf5.g.removeAllViews();
            rf5.g.addView(rf5.h);
            int i = 0;
            while (true) {
                ArrayList<String> arrayList = this.f9443a;
                if (i < arrayList.size()) {
                    View inflate = LayoutInflater.from(rf5.f9442a).inflate(R$layout.base_details_tab_item, (ViewGroup) null, false);
                    int indexOf = arrayList.get(i).indexOf(58);
                    ((TextView) inflate.findViewById(R$id.details_tablerow_left)).setText(arrayList.get(i).substring(0, indexOf).trim());
                    ((TextView) inflate.findViewById(R$id.details_tablerow_separator)).setText("");
                    ((TextView) inflate.findViewById(R$id.details_tablerow_right)).setText(arrayList.get(i).substring(indexOf + 1));
                    if (i == arrayList.size() - 1) {
                        inflate.findViewById(R$id.divider_line).setVisibility(8);
                    }
                    rf5.g.addView(inflate);
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.f9443a.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return rf5.this.f.d(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return (long) i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView;
            if (view == null) {
                textView = (TextView) LayoutInflater.from(rf5.this.f9442a).inflate(R$layout.base_details, viewGroup, false);
            } else {
                textView = (TextView) view;
            }
            textView.setText(this.f9443a.get(i));
            return textView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            return false;
        }
    }

    public rf5(BaseActivity baseActivity, vjc vjc) {
        this.f9442a = baseActivity;
        this.f = vjc;
    }
}
