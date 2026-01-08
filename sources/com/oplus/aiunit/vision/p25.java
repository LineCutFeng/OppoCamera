package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.oplus.gallery.framework.abilities.cast.protocol.dlna.os12dlna.DLNADeviceListActivity;

/* compiled from: DLNADeviceListActivity.java */
/* loaded from: classes9.dex */
public final class p25 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DLNADeviceListActivity f8319a;

    public p25(DLNADeviceListActivity dLNADeviceListActivity) {
        this.f8319a = dLNADeviceListActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        kg8.d("DLNADeviceListActivity", "onListItemClickRespond, position:" + i);
        Intent intent = new Intent();
        intent.putExtra("result_dlna_index", i);
        DLNADeviceListActivity dLNADeviceListActivity = this.f8319a;
        dLNADeviceListActivity.setResult(-1, intent);
        dLNADeviceListActivity.finish();
    }
}
