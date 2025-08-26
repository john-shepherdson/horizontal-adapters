# interoperability_registry_python_client_full.InteroperabilityRecordApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add3**](InteroperabilityRecordApi.md#add3) | **POST** /interoperabilityRecord | Creates a new Interoperability Record.
[**add8**](InteroperabilityRecordApi.md#add8) | **POST** /interoperabilityRecord/addInteroperabilityRecordBundle | 
[**add_bulk5**](InteroperabilityRecordApi.md#add_bulk5) | **POST** /interoperabilityRecord/addBulk | 
[**add_draft_interoperability_record**](InteroperabilityRecordApi.md#add_draft_interoperability_record) | **POST** /interoperabilityRecord/draft | 
[**audit_resource1**](InteroperabilityRecordApi.md#audit_resource1) | **PATCH** /interoperabilityRecord/auditResource/{prefix}/{suffix} | 
[**delete4**](InteroperabilityRecordApi.md#delete4) | **DELETE** /interoperabilityRecord/{prefix}/{suffix} | 
[**delete_draft_interoperability_record**](InteroperabilityRecordApi.md#delete_draft_interoperability_record) | **DELETE** /interoperabilityRecord/draft/{prefix}/{suffix} | 
[**get_all12**](InteroperabilityRecordApi.md#get_all12) | **GET** /interoperabilityRecord/all | Get all Interoperability Records
[**get_all_bundles11**](InteroperabilityRecordApi.md#get_all_bundles11) | **GET** /interoperabilityRecord/bundle/all | Get all Interoperability Record Bundles
[**get_all_interoperability_record_related_resources**](InteroperabilityRecordApi.md#get_all_interoperability_record_related_resources) | **GET** /interoperabilityRecord/relatedResources/{prefix}/{suffix} | Returns the Related Resources of a specific Interoperability Record given its id.
[**get_draft_interoperability_record**](InteroperabilityRecordApi.md#get_draft_interoperability_record) | **GET** /interoperabilityRecord/draft/{prefix}/{suffix} | 
[**get_interoperability_record**](InteroperabilityRecordApi.md#get_interoperability_record) | **GET** /interoperabilityRecord/{prefix}/{suffix} | Returns the Interoperability Record with the given id.
[**get_interoperability_record_bundle**](InteroperabilityRecordApi.md#get_interoperability_record_bundle) | **GET** /interoperabilityRecord/bundle/{prefix}/{suffix} | 
[**get_interoperability_records_by_provider**](InteroperabilityRecordApi.md#get_interoperability_records_by_provider) | **GET** /interoperabilityRecord/byProvider/{prefix}/{suffix} | 
[**get_my_draft_interoperability_records**](InteroperabilityRecordApi.md#get_my_draft_interoperability_records) | **GET** /interoperabilityRecord/draft/getMyDraftInteroperabilityRecords | 
[**get_my_interoperability_records**](InteroperabilityRecordApi.md#get_my_interoperability_records) | **GET** /interoperabilityRecord/getMyInteroperabilityRecords | 
[**logging_info_history3**](InteroperabilityRecordApi.md#logging_info_history3) | **GET** /interoperabilityRecord/loggingInfoHistory/{prefix}/{suffix} | 
[**set_active3**](InteroperabilityRecordApi.md#set_active3) | **PATCH** /interoperabilityRecord/publish/{prefix}/{suffix} | 
[**suspend_interoperability_record**](InteroperabilityRecordApi.md#suspend_interoperability_record) | **PUT** /interoperabilityRecord/suspend | Suspends a specific Interoperability Record.
[**transform_to_interoperability_record**](InteroperabilityRecordApi.md#transform_to_interoperability_record) | **PUT** /interoperabilityRecord/draft/transform | 
[**update4**](InteroperabilityRecordApi.md#update4) | **PUT** /interoperabilityRecord | Updates the InteroperabilityRecord with the given id.
[**update5**](InteroperabilityRecordApi.md#update5) | **PUT** /interoperabilityRecord/updateInteroperabilityRecordBundle | 
[**update_draft_interoperability_record**](InteroperabilityRecordApi.md#update_draft_interoperability_record) | **PUT** /interoperabilityRecord/draft | 
[**validate4**](InteroperabilityRecordApi.md#validate4) | **POST** /interoperabilityRecord/validate | Validates the Interoperability Record without actually changing the repository.
[**verify**](InteroperabilityRecordApi.md#verify) | **PATCH** /interoperabilityRecord/verify/{prefix}/{suffix} | 


# **add3**
> InteroperabilityRecord add3(interoperability_record)

Creates a new Interoperability Record.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Creates a new Interoperability Record.
        api_response = api_instance.add3(interoperability_record)
        print("The response of InteroperabilityRecordApi->add3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->add3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **add8**
> InteroperabilityRecordBundle add8(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record_bundle = interoperability_registry_python_client_full.InteroperabilityRecordBundle() # InteroperabilityRecordBundle | 

    try:
        api_response = api_instance.add8(interoperability_record_bundle)
        print("The response of InteroperabilityRecordApi->add8:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->add8: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **add_bulk5**
> add_bulk5(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record_bundle = [interoperability_registry_python_client_full.InteroperabilityRecordBundle()] # List[InteroperabilityRecordBundle] | 

    try:
        api_instance.add_bulk5(interoperability_record_bundle)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->add_bulk5: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)|  | 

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

# **add_draft_interoperability_record**
> InteroperabilityRecord add_draft_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.add_draft_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordApi->add_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->add_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **audit_resource1**
> InteroperabilityRecordBundle audit_resource1(prefix, suffix, catalogue_id, action_type, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'catalogue_id_example' # str | 
    action_type = 'action_type_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_response = api_instance.audit_resource1(prefix, suffix, catalogue_id, action_type, comment=comment)
        print("The response of InteroperabilityRecordApi->audit_resource1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->audit_resource1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | 
 **action_type** | **str**|  | 
 **comment** | **str**|  | [optional] 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **delete4**
> InteroperabilityRecord delete4(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete4(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordApi->delete4:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->delete4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **delete_draft_interoperability_record**
> InteroperabilityRecord delete_draft_interoperability_record(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.delete_draft_interoperability_record(prefix, suffix)
        print("The response of InteroperabilityRecordApi->delete_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->delete_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **get_all12**
> PagingInteroperabilityRecord get_all12(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Get all Interoperability Records

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.paging_interoperability_record import PagingInteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        # Get all Interoperability Records
        api_response = api_instance.get_all12(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of InteroperabilityRecordApi->get_all12:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_all12: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingInteroperabilityRecord**](PagingInteroperabilityRecord.md)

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

# **get_all_bundles11**
> PagingInteroperabilityRecordBundle get_all_bundles11(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Get all Interoperability Record Bundles

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.paging_interoperability_record_bundle import PagingInteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        # Get all Interoperability Record Bundles
        api_response = api_instance.get_all_bundles11(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of InteroperabilityRecordApi->get_all_bundles11:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_all_bundles11: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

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

# **get_all_interoperability_record_related_resources**
> List[str] get_all_interoperability_record_related_resources(prefix, suffix)

Returns the Related Resources of a specific Interoperability Record given its id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        # Returns the Related Resources of a specific Interoperability Record given its id.
        api_response = api_instance.get_all_interoperability_record_related_resources(prefix, suffix)
        print("The response of InteroperabilityRecordApi->get_all_interoperability_record_related_resources:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_all_interoperability_record_related_resources: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

**List[str]**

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

# **get_draft_interoperability_record**
> InteroperabilityRecord get_draft_interoperability_record(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.get_draft_interoperability_record(prefix, suffix)
        print("The response of InteroperabilityRecordApi->get_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **get_interoperability_record**
> InteroperabilityRecord get_interoperability_record(prefix, suffix, catalogue_id=catalogue_id)

Returns the Interoperability Record with the given id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        # Returns the Interoperability Record with the given id.
        api_response = api_instance.get_interoperability_record(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordApi->get_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **get_interoperability_record_bundle**
> InteroperabilityRecordBundle get_interoperability_record_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.get_interoperability_record_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordApi->get_interoperability_record_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_interoperability_record_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **get_interoperability_records_by_provider**
> PagingInteroperabilityRecordBundle get_interoperability_records_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.paging_interoperability_record_bundle import PagingInteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_interoperability_records_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of InteroperabilityRecordApi->get_interoperability_records_by_provider:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_interoperability_records_by_provider: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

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

# **get_my_draft_interoperability_records**
> List[InteroperabilityRecordBundle] get_my_draft_interoperability_records()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)

    try:
        api_response = api_instance.get_my_draft_interoperability_records()
        print("The response of InteroperabilityRecordApi->get_my_draft_interoperability_records:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_my_draft_interoperability_records: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)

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

# **get_my_interoperability_records**
> List[InteroperabilityRecordBundle] get_my_interoperability_records()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)

    try:
        api_response = api_instance.get_my_interoperability_records()
        print("The response of InteroperabilityRecordApi->get_my_interoperability_records:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->get_my_interoperability_records: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md)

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

# **logging_info_history3**
> PagingLoggingInfo logging_info_history3(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.paging_logging_info import PagingLoggingInfo
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.logging_info_history3(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of InteroperabilityRecordApi->logging_info_history3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->logging_info_history3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

### Return type

[**PagingLoggingInfo**](PagingLoggingInfo.md)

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

# **set_active3**
> InteroperabilityRecordBundle set_active3(prefix, suffix, active)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool | 

    try:
        api_response = api_instance.set_active3(prefix, suffix, active)
        print("The response of InteroperabilityRecordApi->set_active3:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->set_active3: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **suspend_interoperability_record**
> InteroperabilityRecordBundle suspend_interoperability_record(interoperability_record_id, catalogue_id, suspend)

Suspends a specific Interoperability Record.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record_id = 'interoperability_record_id_example' # str | 
    catalogue_id = 'catalogue_id_example' # str | 
    suspend = True # bool | 

    try:
        # Suspends a specific Interoperability Record.
        api_response = api_instance.suspend_interoperability_record(interoperability_record_id, catalogue_id, suspend)
        print("The response of InteroperabilityRecordApi->suspend_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->suspend_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_id** | **str**|  | 
 **catalogue_id** | **str**|  | 
 **suspend** | **bool**|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **transform_to_interoperability_record**
> InteroperabilityRecord transform_to_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.transform_to_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordApi->transform_to_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->transform_to_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **update4**
> InteroperabilityRecord update4(interoperability_record)

Updates the InteroperabilityRecord with the given id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Updates the InteroperabilityRecord with the given id.
        api_response = api_instance.update4(interoperability_record)
        print("The response of InteroperabilityRecordApi->update4:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->update4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **update5**
> InteroperabilityRecordBundle update5(interoperability_record_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record_bundle = interoperability_registry_python_client_full.InteroperabilityRecordBundle() # InteroperabilityRecordBundle | 

    try:
        api_response = api_instance.update5(interoperability_record_bundle)
        print("The response of InteroperabilityRecordApi->update5:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->update5: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record_bundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

# **update_draft_interoperability_record**
> InteroperabilityRecord update_draft_interoperability_record(interoperability_record)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        api_response = api_instance.update_draft_interoperability_record(interoperability_record)
        print("The response of InteroperabilityRecordApi->update_draft_interoperability_record:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->update_draft_interoperability_record: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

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

# **validate4**
> validate4(interoperability_record)

Validates the Interoperability Record without actually changing the repository.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record import InteroperabilityRecord
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    interoperability_record = interoperability_registry_python_client_full.InteroperabilityRecord() # InteroperabilityRecord | 

    try:
        # Validates the Interoperability Record without actually changing the repository.
        api_instance.validate4(interoperability_record)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->validate4: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **interoperability_record** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | 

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

# **verify**
> InteroperabilityRecordBundle verify(prefix, suffix, active=active, status=status)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import interoperability_registry_python_client_full
from interoperability_registry_python_client_full.models.interoperability_record_bundle import InteroperabilityRecordBundle
from interoperability_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = interoperability_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = interoperability_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with interoperability_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = interoperability_registry_python_client_full.InteroperabilityRecordApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool |  (optional)
    status = 'status_example' # str |  (optional)

    try:
        api_response = api_instance.verify(prefix, suffix, active=active, status=status)
        print("The response of InteroperabilityRecordApi->verify:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling InteroperabilityRecordApi->verify: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | [optional] 
 **status** | **str**|  | [optional] 

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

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

