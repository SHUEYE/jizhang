package com.cxincx.jz.utils;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
class SemanticUtil$ChineseCharSequence extends ArrayList<d> {
    public SemanticUtil$ChineseCharSequence() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
    public static SemanticUtil$ChineseCharSequence parse(String str) {
        SemanticUtil$ChineseCharSequence semanticUtil$ChineseCharSequence = new SemanticUtil$ChineseCharSequence();
        boolean z4 = true;
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            d dVar = new d();
            switch (cCharAt) {
                case 19968:
                case 22777:
                    dVar.f2413b = 1;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 19971:
                case 26578:
                    dVar.f2413b = 7;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 19975:
                case 33836:
                    dVar.c = Float.valueOf(10000.0f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 19977:
                case 21441:
                    dVar.f2413b = 3;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20004:
                case 20108:
                case 20457:
                case 36144:
                    dVar.f2413b = 2;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20061:
                case 29590:
                    dVar.f2413b = 9;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20116:
                case 20237:
                    dVar.f2413b = 5;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20159:
                    dVar.c = Float.valueOf(1.0E8f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20191:
                case 21315:
                    dVar.c = Float.valueOf(1000.0f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20336:
                case 30334:
                    dVar.c = Float.valueOf(100.0f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20803:
                case 22359:
                case 28857:
                    dVar.c = Float.valueOf(1.0f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20843:
                case 25420:
                    dVar.f2413b = 8;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20845:
                case 38470:
                    dVar.f2413b = 6;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 20998:
                    dVar.c = Float.valueOf(0.01f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 21313:
                case 25342:
                    dVar.c = Float.valueOf(10.0f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 22235:
                case 32902:
                    dVar.f2413b = 4;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 27611:
                case 35282:
                    dVar.c = Float.valueOf(0.1f);
                    dVar.f2412a = false;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                case 38646:
                    dVar.f2413b = 0;
                    dVar.f2412a = true;
                    semanticUtil$ChineseCharSequence.add(dVar);
                    z4 = false;
                    break;
                default:
                    if (z4) {
                    }
                    break;
            }
            if (!semanticUtil$ChineseCharSequence.isEmpty()) {
                Collections.reverse(semanticUtil$ChineseCharSequence);
                if (semanticUtil$ChineseCharSequence.get(0).c != null && semanticUtil$ChineseCharSequence.get(0).c.floatValue() == 10.0f) {
                    semanticUtil$ChineseCharSequence.get(0).f2412a = true;
                    semanticUtil$ChineseCharSequence.get(0).f2413b = 10;
                    semanticUtil$ChineseCharSequence.get(0).c = null;
                }
            }
            return semanticUtil$ChineseCharSequence;
        }
        if (!semanticUtil$ChineseCharSequence.isEmpty()) {
            Collections.reverse(semanticUtil$ChineseCharSequence);
            if (semanticUtil$ChineseCharSequence.get(0).c != null) {
                semanticUtil$ChineseCharSequence.get(0).f2412a = true;
                semanticUtil$ChineseCharSequence.get(0).f2413b = 10;
                semanticUtil$ChineseCharSequence.get(0).c = null;
            }
        }
        return semanticUtil$ChineseCharSequence;
    }
}
