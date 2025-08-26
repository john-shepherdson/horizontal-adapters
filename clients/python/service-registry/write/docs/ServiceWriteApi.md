# service_registry_python_client_write.ServiceWriteApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add_draft_service**](ServiceWriteApi.md#add_draft_service) | **POST** /service/draft | 
[**add_service**](ServiceWriteApi.md#add_service) | **POST** /service | Creates a new Resource.
[**delete2**](ServiceWriteApi.md#delete2) | **DELETE** /service/{prefix}/{suffix} | 
[**delete_draft_service**](ServiceWriteApi.md#delete_draft_service) | **DELETE** /service/draft/{prefix}/{suffix} | 
[**set_active1**](ServiceWriteApi.md#set_active1) | **PATCH** /service/publish/{prefix}/{suffix} | 
[**transform_service**](ServiceWriteApi.md#transform_service) | **PUT** /service/draft/transform | 
[**update_draft_service**](ServiceWriteApi.md#update_draft_service) | **PUT** /service/draft | 
[**update_service**](ServiceWriteApi.md#update_service) | **PUT** /service | Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
[**validate2**](ServiceWriteApi.md#validate2) | **POST** /service/validate | Validates the Service without actually changing the repository.


# **add_draft_service**
> Service add_draft_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 

    try:
        api_response = api_instance.add_draft_service(service)
        print("The response of ServiceWriteApi->add_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->add_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_service**
> Service add_service(service)

Creates a new Resource.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 

    try:
        # Creates a new Resource.
        api_response = api_instance.add_service(service)
        print("The response of ServiceWriteApi->add_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->add_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete2**
> ServiceBundle delete2(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service_bundle import ServiceBundle
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete2(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceWriteApi->delete2:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->delete2: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete_draft_service**
> Service delete_draft_service(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.delete_draft_service(prefix, suffix)
        print("The response of ServiceWriteApi->delete_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->delete_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **set_active1**
> ServiceBundle set_active1(prefix, suffix, active)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service_bundle import ServiceBundle
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool | 

    try:
        api_response = api_instance.set_active1(prefix, suffix, active)
        print("The response of ServiceWriteApi->set_active1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->set_active1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **transform_service**
> Service transform_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 

    try:
        api_response = api_instance.transform_service(service)
        print("The response of ServiceWriteApi->transform_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->transform_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_draft_service**
> Service update_draft_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 

    try:
        api_response = api_instance.update_draft_service(service)
        print("The response of ServiceWriteApi->update_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->update_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_service**
> Service update_service(service, comment=comment)

Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 
    comment = 'comment_example' # str |  (optional)

    try:
        # Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
        api_response = api_instance.update_service(service, comment=comment)
        print("The response of ServiceWriteApi->update_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->update_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 
 **comment** | **str**|  | [optional] 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **validate2**
> validate2(service)

Validates the Service without actually changing the repository.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_write
from service_registry_python_client_write.models.service import Service
from service_registry_python_client_write.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_write.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_write.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_write.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_write.ServiceWriteApi(api_client)
    service = service_registry_python_client_write.Service() # Service | 

    try:
        # Validates the Service without actually changing the repository.
        api_instance.validate2(service)
    except Exception as e:
        print("Exception when calling ServiceWriteApi->validate2: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

