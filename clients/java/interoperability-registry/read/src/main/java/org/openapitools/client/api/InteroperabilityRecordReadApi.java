package org.openapitools.client.api;

import org.openapitools.client.ApiClient;

import org.openapitools.client.model.InteroperabilityRecord;
import org.openapitools.client.model.InteroperabilityRecordBundle;
import org.openapitools.client.model.PagingInteroperabilityRecord;
import org.openapitools.client.model.PagingInteroperabilityRecordBundle;
import org.openapitools.client.model.PagingLoggingInfo;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-08-26T13:49:06.457250686+03:00[Europe/Athens]", comments = "Generator version: 7.14.0")
public class InteroperabilityRecordReadApi {
    private ApiClient apiClient;

    public InteroperabilityRecordReadApi() {
        this(new ApiClient());
    }

    public InteroperabilityRecordReadApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    
    /**
     * Get all Interoperability Records
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingInteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAll12RequestCreation(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspended", suspended));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingInteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get all Interoperability Records
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingInteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingInteroperabilityRecord> getAll12(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecord>() {};
        return getAll12RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * Get all Interoperability Records
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingInteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingInteroperabilityRecord>> getAll12WithHttpInfo(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecord>() {};
        return getAll12RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * Get all Interoperability Records
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAll12WithResponseSpec(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getAll12RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * Get all Interoperability Record Bundles
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingInteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAllBundles11RequestCreation(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "suspended", suspended));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue", catalogue));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/bundle/all", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Get all Interoperability Record Bundles
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return PagingInteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingInteroperabilityRecordBundle> getAllBundles11(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return getAllBundles11RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).bodyToMono(localVarReturnType);
    }

    /**
     * Get all Interoperability Record Bundles
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseEntity&lt;PagingInteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingInteroperabilityRecordBundle>> getAllBundles11WithHttpInfo(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return getAllBundles11RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue).toEntity(localVarReturnType);
    }

    /**
     * Get all Interoperability Record Bundles
     * 
     * <p><b>200</b> - OK
     * @param suspended Suspended
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @param catalogue Catalogue ID
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAllBundles11WithResponseSpec(@javax.annotation.Nullable Boolean suspended, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order, @javax.annotation.Nullable String catalogue) throws WebClientResponseException {
        return getAllBundles11RequestCreation(suspended, keyword, from, quantity, sort, order, catalogue);
    }

    /**
     * Returns the Related Resources of a specific Interoperability Record given its id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return List&lt;String&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getAllInteroperabilityRecordRelatedResourcesRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getAllInteroperabilityRecordRelatedResources", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getAllInteroperabilityRecordRelatedResources", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<List<String>> localVarReturnType = new ParameterizedTypeReference<List<String>>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/relatedResources/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Returns the Related Resources of a specific Interoperability Record given its id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return List&lt;String&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<List<String>> getAllInteroperabilityRecordRelatedResources(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<List<String>> localVarReturnType = new ParameterizedTypeReference<List<String>>() {};
        return getAllInteroperabilityRecordRelatedResourcesRequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * Returns the Related Resources of a specific Interoperability Record given its id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseEntity&lt;List&lt;String&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<List<String>>> getAllInteroperabilityRecordRelatedResourcesWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<List<String>> localVarReturnType = new ParameterizedTypeReference<List<String>>() {};
        return getAllInteroperabilityRecordRelatedResourcesRequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * Returns the Related Resources of a specific Interoperability Record given its id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getAllInteroperabilityRecordRelatedResourcesWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return getAllInteroperabilityRecordRelatedResourcesRequestCreation(prefix, suffix);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getDraftInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getDraftInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> getDraftInteroperabilityRecord(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return getDraftInteroperabilityRecordRequestCreation(prefix, suffix).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> getDraftInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return getDraftInteroperabilityRecordRequestCreation(prefix, suffix).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getDraftInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix) throws WebClientResponseException {
        return getDraftInteroperabilityRecordRequestCreation(prefix, suffix);
    }

    /**
     * Returns the Interoperability Record with the given id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getInteroperabilityRecordRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getInteroperabilityRecord", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * Returns the Interoperability Record with the given id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecord
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecord> getInteroperabilityRecord(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return getInteroperabilityRecordRequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * Returns the Interoperability Record with the given id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;InteroperabilityRecord&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecord>> getInteroperabilityRecordWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecord> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecord>() {};
        return getInteroperabilityRecordRequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * Returns the Interoperability Record with the given id.
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getInteroperabilityRecordWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return getInteroperabilityRecordRequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getInteroperabilityRecordBundleRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getInteroperabilityRecordBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getInteroperabilityRecordBundle", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/bundle/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return InteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<InteroperabilityRecordBundle> getInteroperabilityRecordBundle(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getInteroperabilityRecordBundleRequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<InteroperabilityRecordBundle>> getInteroperabilityRecordBundleWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getInteroperabilityRecordBundleRequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getInteroperabilityRecordBundleWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return getInteroperabilityRecordBundleRequestCreation(prefix, suffix, catalogueId);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingInteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getInteroperabilityRecordsByProviderRequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling getInteroperabilityRecordsByProvider", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling getInteroperabilityRecordsByProvider", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "keyword", keyword));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "quantity", quantity));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "order", order));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/byProvider/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return PagingInteroperabilityRecordBundle
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingInteroperabilityRecordBundle> getInteroperabilityRecordsByProvider(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return getInteroperabilityRecordsByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseEntity&lt;PagingInteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingInteroperabilityRecordBundle>> getInteroperabilityRecordsByProviderWithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        ParameterizedTypeReference<PagingInteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<PagingInteroperabilityRecordBundle>() {};
        return getInteroperabilityRecordsByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @param keyword Keyword to refine the search
     * @param from Starting index in the result set
     * @param quantity Quantity to be fetched
     * @param sort Field to use for sorting
     * @param order Order of results
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getInteroperabilityRecordsByProviderWithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId, @javax.annotation.Nullable String keyword, @javax.annotation.Nullable String from, @javax.annotation.Nullable String quantity, @javax.annotation.Nullable String sort, @javax.annotation.Nullable String order) throws WebClientResponseException {
        return getInteroperabilityRecordsByProviderRequestCreation(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMyDraftInteroperabilityRecordsRequestCreation() throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/draft/getMyDraftInteroperabilityRecords", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Flux<InteroperabilityRecordBundle> getMyDraftInteroperabilityRecords() throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getMyDraftInteroperabilityRecordsRequestCreation().bodyToFlux(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseEntity&lt;List&lt;InteroperabilityRecordBundle&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<List<InteroperabilityRecordBundle>>> getMyDraftInteroperabilityRecordsWithHttpInfo() throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getMyDraftInteroperabilityRecordsRequestCreation().toEntityList(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMyDraftInteroperabilityRecordsWithResponseSpec() throws WebClientResponseException {
        return getMyDraftInteroperabilityRecordsRequestCreation();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec getMyInteroperabilityRecordsRequestCreation() throws WebClientResponseException {
        Object postBody = null;
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/getMyInteroperabilityRecords", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return List&lt;InteroperabilityRecordBundle&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Flux<InteroperabilityRecordBundle> getMyInteroperabilityRecords() throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getMyInteroperabilityRecordsRequestCreation().bodyToFlux(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseEntity&lt;List&lt;InteroperabilityRecordBundle&gt;&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<List<InteroperabilityRecordBundle>>> getMyInteroperabilityRecordsWithHttpInfo() throws WebClientResponseException {
        ParameterizedTypeReference<InteroperabilityRecordBundle> localVarReturnType = new ParameterizedTypeReference<InteroperabilityRecordBundle>() {};
        return getMyInteroperabilityRecordsRequestCreation().toEntityList(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec getMyInteroperabilityRecordsWithResponseSpec() throws WebClientResponseException {
        return getMyInteroperabilityRecordsRequestCreation();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return PagingLoggingInfo
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    private ResponseSpec loggingInfoHistory3RequestCreation(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        Object postBody = null;
        // verify the required parameter 'prefix' is set
        if (prefix == null) {
            throw new WebClientResponseException("Missing the required parameter 'prefix' when calling loggingInfoHistory3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // verify the required parameter 'suffix' is set
        if (suffix == null) {
            throw new WebClientResponseException("Missing the required parameter 'suffix' when calling loggingInfoHistory3", HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), null, null, null);
        }
        // create path and map variables
        final Map<String, Object> pathParams = new HashMap<String, Object>();

        pathParams.put("prefix", prefix);
        pathParams.put("suffix", suffix);

        final MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders headerParams = new HttpHeaders();
        final MultiValueMap<String, String> cookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> formParams = new LinkedMultiValueMap<String, Object>();

        queryParams.putAll(apiClient.parameterToMultiValueMap(null, "catalogue_id", catalogueId));
        
        final String[] localVarAccepts = { 
            "application/json"
        };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-key" };

        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return apiClient.invokeAPI("/interoperabilityRecord/loggingInfoHistory/{prefix}/{suffix}", HttpMethod.GET, pathParams, queryParams, postBody, headerParams, cookieParams, formParams, localVarAccept, localVarContentType, localVarAuthNames, localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return PagingLoggingInfo
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<PagingLoggingInfo> loggingInfoHistory3(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return loggingInfoHistory3RequestCreation(prefix, suffix, catalogueId).bodyToMono(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseEntity&lt;PagingLoggingInfo&gt;
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public Mono<ResponseEntity<PagingLoggingInfo>> loggingInfoHistory3WithHttpInfo(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        ParameterizedTypeReference<PagingLoggingInfo> localVarReturnType = new ParameterizedTypeReference<PagingLoggingInfo>() {};
        return loggingInfoHistory3RequestCreation(prefix, suffix, catalogueId).toEntity(localVarReturnType);
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param prefix The left part of the ID before the &#39;/&#39;
     * @param suffix The right part of the ID after the &#39;/&#39;
     * @param catalogueId The catalogueId parameter
     * @return ResponseSpec
     * @throws WebClientResponseException if an error occurs while attempting to invoke the API
     */
    public ResponseSpec loggingInfoHistory3WithResponseSpec(@javax.annotation.Nonnull String prefix, @javax.annotation.Nonnull String suffix, @javax.annotation.Nullable String catalogueId) throws WebClientResponseException {
        return loggingInfoHistory3RequestCreation(prefix, suffix, catalogueId);
    }
}
