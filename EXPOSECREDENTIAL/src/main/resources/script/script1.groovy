import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import com.sap.it.api.ITApiFactory;
import com.sap.it.api.securestore.SecureStoreService
import com.sap.it.api.securestore.UserCredential
import com.sap.it.api.securestore.exception.SecureStoreException

def Message processData(Message message) {
    def properties = message.getProperties();
    def Credential = properties.get('ZCredentialName');
    def secureStorageService =  ITApiFactory.getService(SecureStoreService.class, null);
    try{
		//fetch client secret
        def sp_clientSecret = secureStorageService.getUserCredential(Credential);
        def final_clientsecret = sp_clientSecret.getPassword().toString();
        message.setProperty("ZClientSecret", final_clientsecret);
		
		/*
		//fetch client id
		def sp_clientId = secureStorageService.getUserCredential("SP_BB_CLIENTID");
        def final_clientid = sp_clientId.getPassword().toString();
        message.setProperty("clientId", final_clientid);*/
		
    } catch(Exception e){
        throw new SecureStoreException("Secure Parameter not available")
    }
    return message;
}