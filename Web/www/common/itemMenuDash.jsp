<logic:iterate id="item" name="itemsMenu">
    <div class="card item" id="<bean:write name='item' property='itemId'/>" data-toggle="tooltip" data-placement="bottom" onclick="showDash('<bean:write name="item" property="itemAxn"/>')">
        <img src="<bean:write name='item' property='itemIcon'/>" class="image icon-sb"/>
        <div class="middle">
            <div class="text"><bean:write name="item" property="itemTitle"/></div>
        </div>
    </div>
</logic:iterate>