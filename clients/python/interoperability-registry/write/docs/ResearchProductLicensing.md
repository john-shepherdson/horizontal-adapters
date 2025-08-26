# ResearchProductLicensing


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**research_product_license_name** | **str** |  | 
**research_product_license_url** | **str** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.research_product_licensing import ResearchProductLicensing

# TODO update the JSON string below
json = "{}"
# create an instance of ResearchProductLicensing from a JSON string
research_product_licensing_instance = ResearchProductLicensing.from_json(json)
# print the JSON string representation of the object
print(ResearchProductLicensing.to_json())

# convert the object into a dict
research_product_licensing_dict = research_product_licensing_instance.to_dict()
# create an instance of ResearchProductLicensing from a dict
research_product_licensing_from_dict = ResearchProductLicensing.from_dict(research_product_licensing_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


