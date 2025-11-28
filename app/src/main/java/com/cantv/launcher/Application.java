//package com.zxy.india_iderlaunhcer.entity;
//
//import android.content.Intent;
//import android.graphics.drawable.Drawable;
//
//public class Application {
//    public String DisplyLabel;
//    public String Type;
//    public String LocalPackageName;
//    public String IconURL;
//    public String MarketURL;
//    public String ApkDownloadURL;
//    public String ContentURL;
//    public String Related;
//    public String Version;
//    public String ID;
//	public String getDisplyLabel() {
//		return DisplyLabel;
//	}
//	public void setDisplyLabel(String displyLabel) {
//		DisplyLabel = displyLabel;
//	}
//	public String getType() {
//		return Type;
//	}
//	public void setType(String type) {
//		Type = type;
//	}
//	public String getLocalPackageName() {
//		return LocalPackageName;
//	}
//	public void setLocalPackageName(String localPackageName) {
//		LocalPackageName = localPackageName;
//	}
//	public String getIconURL() {
//		return IconURL;
//	}
//	public void setIconURL(String iconURL) {
//		IconURL = iconURL;
//	}
//	public String getMarketURL() {
//		return MarketURL;
//	}
//	public void setMarketURL(String marketURL) {
//		MarketURL = marketURL;
//	}
//	public String getApkDownloadURL() {
//		return ApkDownloadURL;
//	}
//	public void setApkDownloadURL(String apkDownloadURL) {
//		ApkDownloadURL = apkDownloadURL;
//	}
//	public String getContentURL() {
//		return ContentURL;
//	}
//	public void setContentURL(String contentURL) {
//		ContentURL = contentURL;
//	}
//	public String getRelated() {
//		return Related;
//	}
//	public void setRelated(String related) {
//		Related = related;
//	}
//	public String getVersion() {
//		return Version;
//	}
//	public void setVersion(String version) {
//		Version = version;
//	}
//	public String getID() {
//		return ID;
//	}
//	public void setID(String iD) {
//		ID = iD;
//	}
//    
//   
//}

package com.cantv.launcher;

import android.content.Intent;
import android.graphics.drawable.Drawable;

public class Application {
    public String label;
    private Drawable icon;
    private Intent in;
    private String packageName;
    private String className;
    private String type;
    String tag;
    private boolean isChecked = false;

	public Application() {
    }

	
    public String getTag() {
		return tag;
	}


	public void setTag(String tag) {
		this.tag = tag;
	}


	public Application(String packageName) {
	this.packageName = packageName;
    }

    public Application(String label, String packageName) {
	this.label = label;
	this.packageName = packageName;
    }

    public String getLabel() {
	return label;
    }

    public void setLabel(String label) {
	this.label = label;
    }

    public Drawable getIcon() {
	return icon;
    }

    public void setIcon(Drawable icon) {
	this.icon = icon;
    }
    
    public Intent getIntent() {
	return in;
    }

    public void setIntent(Intent in) {
	this.in = in;
    }

    public String getPackageName() {
	return packageName;
    }

    public void setPackageName(String packageName) {
	this.packageName = packageName;
    }

    public String getClassName() {
	return className;
    }

    public void setClassName(String className) {
	this.className = className;
    }

    public String getType() {
	return type;
    }

    public void setType(String type) {
	this.type = type;
    }

    @Override
    public boolean equals(Object o) {
    	
    	return this.getPackageName().equals(((Application)o).getPackageName());
    }
    
    public void setChecked(boolean isChecked){
	this.isChecked = isChecked;
    }
    
    public boolean isChecked(){
	return isChecked;
    }
}

