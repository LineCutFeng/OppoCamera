package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import com.oplus.gallery.photoeditor.widget.CameraNestedRecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class son implements COUIChipGroup.OnCheckedStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkCameraSection f10025a;

    public /* synthetic */ son(WatermarkCameraSection watermarkCameraSection) {
        this.f10025a = watermarkCameraSection;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.OnCheckedStateChangeListener
    public final void onCheckedChanged(COUIChipGroup cOUIChipGroup, List list) {
        Context context;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        boolean z;
        boolean z2;
        CameraNestedRecyclerView cameraNestedRecyclerView;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        CameraNestedRecyclerView cameraNestedRecyclerView2;
        LinearLayout linearLayout5;
        boolean z3;
        boolean z4;
        CameraNestedRecyclerView cameraNestedRecyclerView3;
        LinearLayout linearLayout6;
        LinearLayout linearLayout7;
        CameraNestedRecyclerView cameraNestedRecyclerView4;
        CameraNestedRecyclerView cameraNestedRecyclerView5;
        CameraNestedRecyclerView cameraNestedRecyclerView6;
        CameraNestedRecyclerView cameraNestedRecyclerView7;
        CameraNestedRecyclerView cameraNestedRecyclerView8;
        CameraNestedRecyclerView cameraNestedRecyclerView9;
        CameraNestedRecyclerView cameraNestedRecyclerView10;
        LinearLayout linearLayout8;
        int i = WatermarkCameraSection.a1;
        WatermarkCameraSection watermarkCameraSection = this.f10025a;
        Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
        Intrinsics.checkNotNullParameter(cOUIChipGroup, "group");
        Intrinsics.checkNotNullParameter(list, "checkedIds");
        if (list.isEmpty()) {
            kg8.H("WatermarkCameraSection", 3, WatermarkCameraSection.e.INSTANCE);
            return;
        }
        Integer num = (Integer) list.get(0);
        int i2 = R$id.watermark_camera_pic_chip;
        LinearLayout linearLayout9 = null;
        if (num != null && num.intValue() == i2) {
            Context context2 = watermarkCameraSection.h;
            if (context2 != null) {
                watermarkCameraSection.Y0(context2, true);
                TextView textView = watermarkCameraSection.x;
                if (textView != null) {
                    textView.setText(R$string.picture_editor_text_watermark_camera_pic);
                }
                if (watermarkCameraSection.O0()) {
                    watermarkCameraSection.L0();
                } else {
                    ConstraintLayout constraintLayout = watermarkCameraSection.q;
                    if (constraintLayout != null) {
                        linearLayout8 = (LinearLayout) constraintLayout.findViewById(R$id.camera_hassel_style_layout);
                    } else {
                        linearLayout8 = null;
                    }
                    if (linearLayout8 != null) {
                        linearLayout8.setVisibility(8);
                    }
                }
                ConstraintLayout constraintLayout2 = watermarkCameraSection.q;
                if (constraintLayout2 != null) {
                    LinearLayout linearLayout10 = (LinearLayout) constraintLayout2.findViewById(R$id.camera_series_master_sign_layout);
                    ConstraintLayout constraintLayout3 = watermarkCameraSection.q;
                    if (constraintLayout3 != null) {
                        cameraNestedRecyclerView10 = (CameraNestedRecyclerView) constraintLayout3.findViewById(R$id.camera_series_master_sign_list);
                    } else {
                        cameraNestedRecyclerView10 = null;
                    }
                    watermarkCameraSection.V = cameraNestedRecyclerView10;
                    if (cameraNestedRecyclerView10 != null) {
                        Context context3 = constraintLayout2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        cameraNestedRecyclerView10.setLayoutManager(new GalleryLinearLayoutManager(context3, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView11 = watermarkCameraSection.V;
                    if (cameraNestedRecyclerView11 != null) {
                        cameraNestedRecyclerView11.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView11.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J0 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_master_seal, false, false, 6);
                    watermarkCameraSection.W = J0;
                    CameraNestedRecyclerView cameraNestedRecyclerView12 = watermarkCameraSection.V;
                    if (cameraNestedRecyclerView12 != null) {
                        cameraNestedRecyclerView12.setAdapter(J0);
                    }
                }
                ConstraintLayout constraintLayout4 = watermarkCameraSection.q;
                if (constraintLayout4 != null) {
                    LinearLayout linearLayout11 = (LinearLayout) constraintLayout4.findViewById(R$id.camera_series_retro_camera_layout);
                    ConstraintLayout constraintLayout5 = watermarkCameraSection.q;
                    if (constraintLayout5 != null) {
                        cameraNestedRecyclerView9 = (CameraNestedRecyclerView) constraintLayout5.findViewById(R$id.camera_series_retro_camera_list);
                    } else {
                        cameraNestedRecyclerView9 = null;
                    }
                    watermarkCameraSection.X = cameraNestedRecyclerView9;
                    if (cameraNestedRecyclerView9 != null) {
                        Context context4 = constraintLayout4.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        cameraNestedRecyclerView9.setLayoutManager(new GalleryLinearLayoutManager(context4, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView13 = watermarkCameraSection.X;
                    if (cameraNestedRecyclerView13 != null) {
                        cameraNestedRecyclerView13.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView13.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J02 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_classic_camera, false, false, 6);
                    watermarkCameraSection.Y = J02;
                    CameraNestedRecyclerView cameraNestedRecyclerView14 = watermarkCameraSection.X;
                    if (cameraNestedRecyclerView14 != null) {
                        cameraNestedRecyclerView14.setAdapter(J02);
                    }
                }
                ConstraintLayout constraintLayout6 = watermarkCameraSection.q;
                if (constraintLayout6 != null) {
                    LinearLayout linearLayout12 = (LinearLayout) constraintLayout6.findViewById(R$id.camera_series_film_layout);
                    ConstraintLayout constraintLayout7 = watermarkCameraSection.q;
                    if (constraintLayout7 != null) {
                        cameraNestedRecyclerView8 = (CameraNestedRecyclerView) constraintLayout7.findViewById(R$id.camera_series_film_list);
                    } else {
                        cameraNestedRecyclerView8 = null;
                    }
                    watermarkCameraSection.Z = cameraNestedRecyclerView8;
                    if (cameraNestedRecyclerView8 != null) {
                        Context context5 = constraintLayout6.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        cameraNestedRecyclerView8.setLayoutManager(new GalleryLinearLayoutManager(context5, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView15 = watermarkCameraSection.Z;
                    if (cameraNestedRecyclerView15 != null) {
                        cameraNestedRecyclerView15.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView15.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J03 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.picture_editor_text_watermark_master_submission_series, false, false, 6);
                    watermarkCameraSection.a0 = J03;
                    CameraNestedRecyclerView cameraNestedRecyclerView16 = watermarkCameraSection.Z;
                    if (cameraNestedRecyclerView16 != null) {
                        cameraNestedRecyclerView16.setAdapter(J03);
                    }
                }
                ConstraintLayout constraintLayout8 = watermarkCameraSection.q;
                if (constraintLayout8 != null) {
                    LinearLayout linearLayout13 = (LinearLayout) constraintLayout8.findViewById(R$id.camera_series_brand_layout);
                    ConstraintLayout constraintLayout9 = watermarkCameraSection.q;
                    if (constraintLayout9 != null) {
                        cameraNestedRecyclerView7 = (CameraNestedRecyclerView) constraintLayout9.findViewById(R$id.camera_series_brand_list);
                    } else {
                        cameraNestedRecyclerView7 = null;
                    }
                    watermarkCameraSection.b0 = cameraNestedRecyclerView7;
                    if (cameraNestedRecyclerView7 != null) {
                        Context context6 = constraintLayout8.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        cameraNestedRecyclerView7.setLayoutManager(new GalleryLinearLayoutManager(context6, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView17 = watermarkCameraSection.b0;
                    if (cameraNestedRecyclerView17 != null) {
                        cameraNestedRecyclerView17.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView17.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J04 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_brand_power, false, false, 6);
                    watermarkCameraSection.c0 = J04;
                    CameraNestedRecyclerView cameraNestedRecyclerView18 = watermarkCameraSection.b0;
                    if (cameraNestedRecyclerView18 != null) {
                        cameraNestedRecyclerView18.setAdapter(J04);
                    }
                }
                if (((Boolean) watermarkCameraSection.W0.getValue()).booleanValue()) {
                    ConstraintLayout constraintLayout10 = watermarkCameraSection.q;
                    if (constraintLayout10 != null) {
                        linearLayout6 = (LinearLayout) constraintLayout10.findViewById(R$id.camera_realme_brand_style_layout);
                    } else {
                        linearLayout6 = null;
                    }
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout11 = watermarkCameraSection.q;
                    if (constraintLayout11 != null) {
                        linearLayout7 = (LinearLayout) constraintLayout11.findViewById(R$id.camera_series_brand_layout);
                    } else {
                        linearLayout7 = null;
                    }
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout12 = watermarkCameraSection.q;
                    if (constraintLayout12 != null) {
                        LinearLayout linearLayout14 = (LinearLayout) constraintLayout12.findViewById(R$id.camera_realme_brand_layout);
                        ConstraintLayout constraintLayout13 = watermarkCameraSection.q;
                        if (constraintLayout13 != null) {
                            cameraNestedRecyclerView6 = (CameraNestedRecyclerView) constraintLayout13.findViewById(R$id.camera_realme_brand_list);
                        } else {
                            cameraNestedRecyclerView6 = null;
                        }
                        watermarkCameraSection.d0 = cameraNestedRecyclerView6;
                        if (cameraNestedRecyclerView6 != null) {
                            cameraNestedRecyclerView6.setLayoutManager(new LinearLayoutManager(constraintLayout12.getContext(), 0, false));
                        }
                        CameraNestedRecyclerView cameraNestedRecyclerView19 = watermarkCameraSection.d0;
                        if (cameraNestedRecyclerView19 != null) {
                            cameraNestedRecyclerView19.removeItemDecoration(watermarkCameraSection.E0());
                            cameraNestedRecyclerView19.addItemDecoration(watermarkCameraSection.E0());
                        }
                        WatermarkMasterStyleAdapter J05 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_realme_brand_power, false, false, 6);
                        watermarkCameraSection.e0 = J05;
                        CameraNestedRecyclerView cameraNestedRecyclerView20 = watermarkCameraSection.d0;
                        if (cameraNestedRecyclerView20 != null) {
                            cameraNestedRecyclerView20.setAdapter(J05);
                        }
                    }
                    ConstraintLayout constraintLayout14 = watermarkCameraSection.q;
                    if (constraintLayout14 != null) {
                        LinearLayout linearLayout15 = (LinearLayout) constraintLayout14.findViewById(R$id.camera_series_inspiration_layout);
                        ConstraintLayout constraintLayout15 = watermarkCameraSection.q;
                        if (constraintLayout15 != null) {
                            cameraNestedRecyclerView5 = (CameraNestedRecyclerView) constraintLayout15.findViewById(R$id.camera_series_inspiration_list);
                        } else {
                            cameraNestedRecyclerView5 = null;
                        }
                        watermarkCameraSection.f0 = cameraNestedRecyclerView5;
                        if (cameraNestedRecyclerView5 != null) {
                            cameraNestedRecyclerView5.setLayoutManager(new LinearLayoutManager(constraintLayout14.getContext(), 0, false));
                        }
                        CameraNestedRecyclerView cameraNestedRecyclerView21 = watermarkCameraSection.f0;
                        if (cameraNestedRecyclerView21 != null) {
                            cameraNestedRecyclerView21.removeItemDecoration(watermarkCameraSection.E0());
                            cameraNestedRecyclerView21.addItemDecoration(watermarkCameraSection.E0());
                        }
                        WatermarkMasterStyleAdapter J06 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_inspiration_photo, false, false, 6);
                        watermarkCameraSection.g0 = J06;
                        CameraNestedRecyclerView cameraNestedRecyclerView22 = watermarkCameraSection.f0;
                        if (cameraNestedRecyclerView22 != null) {
                            cameraNestedRecyclerView22.setAdapter(J06);
                        }
                    }
                    ConstraintLayout constraintLayout16 = watermarkCameraSection.q;
                    if (constraintLayout16 != null) {
                        LinearLayout linearLayout16 = (LinearLayout) constraintLayout16.findViewById(R$id.camera_memory_layout);
                        ConstraintLayout constraintLayout17 = watermarkCameraSection.q;
                        if (constraintLayout17 != null) {
                            cameraNestedRecyclerView4 = (CameraNestedRecyclerView) constraintLayout17.findViewById(R$id.camera_memory_list);
                        } else {
                            cameraNestedRecyclerView4 = null;
                        }
                        watermarkCameraSection.h0 = cameraNestedRecyclerView4;
                        if (cameraNestedRecyclerView4 != null) {
                            cameraNestedRecyclerView4.setLayoutManager(new LinearLayoutManager(constraintLayout16.getContext(), 0, false));
                        }
                        CameraNestedRecyclerView cameraNestedRecyclerView23 = watermarkCameraSection.h0;
                        if (cameraNestedRecyclerView23 != null) {
                            cameraNestedRecyclerView23.removeItemDecoration(watermarkCameraSection.E0());
                            cameraNestedRecyclerView23.addItemDecoration(watermarkCameraSection.E0());
                        }
                        WatermarkMasterStyleAdapter J07 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.pitcure_edtior_text_watermark_exclusive_memory, false, false, 6);
                        watermarkCameraSection.i0 = J07;
                        CameraNestedRecyclerView cameraNestedRecyclerView24 = watermarkCameraSection.h0;
                        if (cameraNestedRecyclerView24 != null) {
                            cameraNestedRecyclerView24.setAdapter(J07);
                        }
                    }
                }
                ConstraintLayout constraintLayout18 = watermarkCameraSection.q;
                if (constraintLayout18 != null) {
                    LinearLayout linearLayout17 = (LinearLayout) constraintLayout18.findViewById(R$id.camera_text_style_layout);
                    ConstraintLayout constraintLayout19 = watermarkCameraSection.q;
                    if (constraintLayout19 != null) {
                        cameraNestedRecyclerView3 = (CameraNestedRecyclerView) constraintLayout19.findViewById(R$id.camera_text_style_list);
                    } else {
                        cameraNestedRecyclerView3 = null;
                    }
                    watermarkCameraSection.j0 = cameraNestedRecyclerView3;
                    if (cameraNestedRecyclerView3 != null) {
                        Context context7 = constraintLayout18.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        cameraNestedRecyclerView3.setLayoutManager(new GalleryLinearLayoutManager(context7, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView25 = watermarkCameraSection.j0;
                    if (cameraNestedRecyclerView25 != null) {
                        cameraNestedRecyclerView25.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView25.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J08 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.picture_editor_text_watermark_master_text, false, false, 6);
                    watermarkCameraSection.k0 = J08;
                    CameraNestedRecyclerView cameraNestedRecyclerView26 = watermarkCameraSection.j0;
                    if (cameraNestedRecyclerView26 != null) {
                        cameraNestedRecyclerView26.setAdapter(J08);
                    }
                }
                ConstraintLayout constraintLayout20 = watermarkCameraSection.q;
                if (constraintLayout20 != null) {
                    linearLayout9 = (LinearLayout) constraintLayout20.findViewById(R$id.camera_frame_style_layout);
                }
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(0);
                }
                watermarkCameraSection.X0(true);
                String str = watermarkCameraSection.r0;
                if (str == null || StringsKt.isBlank(str)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z5 = !z3;
                COUISwitch cOUISwitch = watermarkCameraSection.u;
                if (cOUISwitch == null || cOUISwitch.isChecked() != z5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    String str2 = watermarkCameraSection.r0;
                    if (str2 == null) {
                        str2 = watermarkCameraSection.t0;
                    }
                    if (str2 != null) {
                        WatermarkCameraSection.U0(watermarkCameraSection, str2, true, false, 8);
                        return;
                    }
                    return;
                }
                COUISwitch cOUISwitch2 = watermarkCameraSection.u;
                if (cOUISwitch2 != null) {
                    cOUISwitch2.setChecked(z5);
                    return;
                }
                return;
            }
            return;
        }
        int i3 = R$id.watermark_camera_video_chip;
        if (num != null && num.intValue() == i3 && (context = watermarkCameraSection.h) != null) {
            watermarkCameraSection.Y0(context, false);
            TextView textView2 = watermarkCameraSection.x;
            if (textView2 != null) {
                textView2.setText(R$string.picture_editor_text_watermark_camera_video);
            }
            if (watermarkCameraSection.O0()) {
                ConstraintLayout constraintLayout21 = watermarkCameraSection.q;
                if (constraintLayout21 != null) {
                    LinearLayout linearLayout18 = (LinearLayout) constraintLayout21.findViewById(R$id.camera_hassel_style_layout);
                    ConstraintLayout constraintLayout22 = watermarkCameraSection.q;
                    if (constraintLayout22 != null) {
                        cameraNestedRecyclerView2 = (CameraNestedRecyclerView) constraintLayout22.findViewById(R$id.camera_hassel_style_list);
                    } else {
                        cameraNestedRecyclerView2 = null;
                    }
                    watermarkCameraSection.O = cameraNestedRecyclerView2;
                    if (cameraNestedRecyclerView2 != null) {
                        Context context8 = constraintLayout21.getContext();
                        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                        cameraNestedRecyclerView2.setLayoutManager(new GalleryLinearLayoutManager(context8, 0, false));
                    }
                    CameraNestedRecyclerView cameraNestedRecyclerView27 = watermarkCameraSection.O;
                    if (cameraNestedRecyclerView27 != null) {
                        cameraNestedRecyclerView27.removeItemDecoration(watermarkCameraSection.E0());
                        cameraNestedRecyclerView27.addItemDecoration(watermarkCameraSection.E0());
                    }
                    WatermarkMasterStyleAdapter J09 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.picture_editor_text_watermark_master_hasselblad, true, false, 4);
                    watermarkCameraSection.P = J09;
                    CameraNestedRecyclerView cameraNestedRecyclerView28 = watermarkCameraSection.O;
                    if (cameraNestedRecyclerView28 != null) {
                        cameraNestedRecyclerView28.setAdapter(J09);
                    }
                    ConstraintLayout constraintLayout23 = watermarkCameraSection.q;
                    if (constraintLayout23 != null) {
                        linearLayout5 = (LinearLayout) constraintLayout23.findViewById(R$id.camera_hassel_xpan_style_layout);
                    } else {
                        linearLayout5 = null;
                    }
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(8);
                    }
                }
            } else {
                ConstraintLayout constraintLayout24 = watermarkCameraSection.q;
                if (constraintLayout24 != null) {
                    linearLayout3 = (LinearLayout) constraintLayout24.findViewById(R$id.camera_hassel_style_layout);
                } else {
                    linearLayout3 = null;
                }
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                ConstraintLayout constraintLayout25 = watermarkCameraSection.q;
                if (constraintLayout25 != null) {
                    linearLayout4 = (LinearLayout) constraintLayout25.findViewById(R$id.camera_hassel_xpan_style_layout);
                } else {
                    linearLayout4 = null;
                }
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
            }
            ConstraintLayout constraintLayout26 = watermarkCameraSection.q;
            if (constraintLayout26 != null) {
                LinearLayout linearLayout19 = (LinearLayout) constraintLayout26.findViewById(R$id.camera_text_style_layout);
                ConstraintLayout constraintLayout27 = watermarkCameraSection.q;
                if (constraintLayout27 != null) {
                    cameraNestedRecyclerView = (CameraNestedRecyclerView) constraintLayout27.findViewById(R$id.camera_text_style_list);
                } else {
                    cameraNestedRecyclerView = null;
                }
                watermarkCameraSection.j0 = cameraNestedRecyclerView;
                if (cameraNestedRecyclerView != null) {
                    Context context9 = constraintLayout26.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    cameraNestedRecyclerView.setLayoutManager(new GalleryLinearLayoutManager(context9, 0, false));
                }
                CameraNestedRecyclerView cameraNestedRecyclerView29 = watermarkCameraSection.j0;
                if (cameraNestedRecyclerView29 != null) {
                    cameraNestedRecyclerView29.removeItemDecoration(watermarkCameraSection.E0());
                    cameraNestedRecyclerView29.addItemDecoration(watermarkCameraSection.E0());
                }
                WatermarkMasterStyleAdapter J010 = WatermarkCameraSection.J0(watermarkCameraSection, R$string.picture_editor_text_watermark_master_text, true, false, 4);
                watermarkCameraSection.k0 = J010;
                CameraNestedRecyclerView cameraNestedRecyclerView30 = watermarkCameraSection.j0;
                if (cameraNestedRecyclerView30 != null) {
                    cameraNestedRecyclerView30.setAdapter(J010);
                }
            }
            ConstraintLayout constraintLayout28 = watermarkCameraSection.q;
            if (constraintLayout28 != null) {
                linearLayout = (LinearLayout) constraintLayout28.findViewById(R$id.camera_restrict_style_layout);
            } else {
                linearLayout = null;
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ConstraintLayout constraintLayout29 = watermarkCameraSection.q;
            if (constraintLayout29 != null) {
                linearLayout2 = (LinearLayout) constraintLayout29.findViewById(R$id.camera_frame_style_layout);
            } else {
                linearLayout2 = null;
            }
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            ConstraintLayout constraintLayout30 = watermarkCameraSection.q;
            if (constraintLayout30 != null) {
                linearLayout9 = (LinearLayout) constraintLayout30.findViewById(R$id.camera_realme_brand_style_layout);
            }
            if (linearLayout9 != null) {
                linearLayout9.setVisibility(8);
            }
            watermarkCameraSection.X0(false);
            String str3 = watermarkCameraSection.s0;
            if (str3 == null || StringsKt.isBlank(str3)) {
                z = true;
            } else {
                z = false;
            }
            boolean z6 = !z;
            COUISwitch cOUISwitch3 = watermarkCameraSection.u;
            if (cOUISwitch3 == null || cOUISwitch3.isChecked() != z6) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String str4 = watermarkCameraSection.s0;
                if (str4 == null) {
                    str4 = watermarkCameraSection.u0;
                }
                if (str4 != null) {
                    WatermarkCameraSection.U0(watermarkCameraSection, str4, true, false, 8);
                    return;
                }
                return;
            }
            COUISwitch cOUISwitch4 = watermarkCameraSection.u;
            if (cOUISwitch4 != null) {
                cOUISwitch4.setChecked(z6);
            }
        }
    }
}
