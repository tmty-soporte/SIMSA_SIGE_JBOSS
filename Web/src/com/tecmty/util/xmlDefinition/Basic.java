package com.tecmty.util.xmlDefinition;

import java.util.Enumeration;
import java.util.Hashtable;


/**
 *
 * @author Luis Angel
 */
public abstract class Basic {
    private Hashtable node;

    public Basic(){
        this.node = new Hashtable();
    }

    public void setTagValue(String tag,String value){
        node.put(tag, value);
    }

    public Object getTagValue(String tag){
        return node.get(tag);
    }

    public void setTagsValues(String tag,String value){
        String[] tagsNames = getAllTagsNames();
        for(int i = 0;i < tagsNames.length;i++){
            if(tag.equals(tagsNames[i])){
                setTagValue(tag,value);
                break;
            }
        }
    }

    public void convert(Hashtable hash){
        Enumeration keys = hash.keys();
        while(keys.hasMoreElements()){
              String key = (String)keys.nextElement();
              setTagsValues(key, hash.get(key).toString());
        }
    }

    public abstract String[] getAllTagsNames();

    public abstract String[] getObligatoryTagsNames();

    public boolean containAllTags(Enumeration tags){
        Enumeration eTags = tags;
        String[] aTags = getAllTagsNames();
        int sizeTags = aTags.length;
        int equalTags = 0;
        while(eTags.hasMoreElements()){
                String key = ((String)eTags.nextElement()).toUpperCase();
                forExecute:
                for(int i = 0;i < sizeTags; i++){
                    String tag = aTags[i];
                    if(key.equals(tag)){
                        equalTags++;
                        continue forExecute;
                    }
               }
        }

        if(sizeTags == equalTags){
            return true;
        }

        return false;
    }

    public boolean containAllObligatoryTags(Enumeration tags){
        Enumeration eTags = tags;
        String[] aTags = getObligatoryTagsNames();
        int sizeTags = aTags.length;
        int equalTags = 0;
        while(eTags.hasMoreElements()){
                String key = ((String)eTags.nextElement()).toUpperCase();
                forExecute:
                for(int i = 0;i < sizeTags; i++){
                    String tag = aTags[i];
                    if(key.equals(tag)){
                        equalTags++;
                        continue forExecute;
                    }
               }
        }

        if(sizeTags == equalTags){
            return true;
        }

        return false;
    }

    public boolean notNullValues_AllTags(){
            String[] aTags = getAllTagsNames();
        int sizeTags = aTags.length;
        for(int i = 0;i < sizeTags; i++){
            String tag = aTags[i];
            if(getTagValue(tag) == null){
                return false;
            }
        }

        return true;
    }

    public boolean notNullValues_ObligatoryTags(){
        String[] aTags = getObligatoryTagsNames();
        int sizeTags = aTags.length;
        for(int i = 0;i < sizeTags; i++){
            String tag = aTags[i];
            if(getTagValue(tag) == null){
                return false;
            }
        }

        return true;
    }

    public int num_NotNullValues_AllTags(){
        int iRet = 0;
        String[] aTags = getAllTagsNames();
        int sizeTags = aTags.length;
        for(int i = 0;i < sizeTags; i++){
            String tag = aTags[i];
            if(getTagValue(tag) != null){
                iRet++;
            }
        }

        return iRet;
    }

    public int num_NotNullValues_ObligatoryTags(){
        int iRet = 0;
        String[] aTags = getObligatoryTagsNames();
        int sizeTags = aTags.length;
        for(int i = 0;i < sizeTags; i++){
            String tag = aTags[i];
            if(getTagValue(tag) != null){
                iRet++;
            }
        }

        return iRet;
    }

 }
