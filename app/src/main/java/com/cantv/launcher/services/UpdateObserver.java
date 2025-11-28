package com.cantv.launcher.services;


import com.cantv.launcher.model.TagConfig;

public interface UpdateObserver {

    public void updateConfig(TagConfig config);
    public void shortcutInstalled(String pkgname);
    public String getItemTag();
    public void allDrawedOver();

}
