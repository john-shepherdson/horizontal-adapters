# ServiceWriteApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addDraftService**](ServiceWriteApi.md#addDraftService) | **POST** /service/draft |  |
| [**addService**](ServiceWriteApi.md#addService) | **POST** /service | Creates a new Resource. |
| [**delete2**](ServiceWriteApi.md#delete2) | **DELETE** /service/{prefix}/{suffix} |  |
| [**deleteDraftService**](ServiceWriteApi.md#deleteDraftService) | **DELETE** /service/draft/{prefix}/{suffix} |  |
| [**setActive1**](ServiceWriteApi.md#setActive1) | **PATCH** /service/publish/{prefix}/{suffix} |  |
| [**transformService**](ServiceWriteApi.md#transformService) | **PUT** /service/draft/transform |  |
| [**updateDraftService**](ServiceWriteApi.md#updateDraftService) | **PUT** /service/draft |  |
| [**updateService**](ServiceWriteApi.md#updateService) | **PUT** /service | Updates the Resource assigned the given id with the given Resource, keeping a version of revisions. |
| [**validate2**](ServiceWriteApi.md#validate2) | **POST** /service/validate | Validates the Service without actually changing the repository. |



## addDraftService

> Service addDraftService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.addDraftService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#addDraftService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## addService

> Service addService(service)

Creates a new Resource.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.addService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#addService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## delete2

> ServiceBundle delete2(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.delete2(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#delete2");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **catalogueId** | **String**|  | [optional] [default to eosc] |

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## deleteDraftService

> Service deleteDraftService(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            Service result = apiInstance.deleteDraftService(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#deleteDraftService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## setActive1

> ServiceBundle setActive1(prefix, suffix, active)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        try {
            ServiceBundle result = apiInstance.setActive1(prefix, suffix, active);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#setActive1");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **active** | **Boolean**|  | |

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## transformService

> Service transformService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.transformService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#transformService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## updateDraftService

> Service updateDraftService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.updateDraftService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#updateDraftService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## updateService

> Service updateService(service, comment)

Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        String comment = "comment_example"; // String | 
        try {
            Service result = apiInstance.updateService(service, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#updateService");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |
| **comment** | **String**|  | [optional] |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## validate2

> validate2(service)

Validates the Service without actually changing the repository.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceWriteApi apiInstance = new ServiceWriteApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            apiInstance.validate2(service);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceWriteApi#validate2");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **service** | [**Service**](Service.md)|  | |

### Return type

null (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |

